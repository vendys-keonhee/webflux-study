package kr.co.vendys.vone.webfluxstudy.service.chat;

import java.util.Map;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import kr.co.vendys.vone.webfluxstudy.exception.CustomErrorType;
import kr.co.vendys.vone.webfluxstudy.exception.ErrorTypeException;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatRequest;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatResponse;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmModel;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmType;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.jsonformat.AnswerListResponse;
import kr.co.vendys.vone.webfluxstudy.model.user.chat.UserChatRequest;
import kr.co.vendys.vone.webfluxstudy.model.user.chat.UserChatResponse;
import kr.co.vendys.vone.webfluxstudy.service.llmclient.LlmWebClientService;
import kr.co.vendys.vone.webfluxstudy.util.ChatUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChainOfThoughtServiceImpl implements ChainOfThoughtService {

    private final Map<LlmType, LlmWebClientService> llmWebClientServiceMap;

    private final ObjectMapper objectMapper;

    /**
     * 1단계: 문제 이해하기
     * 2단계: 문제를 단계별로 풀어가기
     * 3단계: 최종 응답
     *
     * 1. 사용자의 요청을 효율적으로 분석하기 위한 단계를 LLM에게 물어봄
     * 2. 분석 단계 별로 LLM에게 요청을 보내어 상세하게 분석
     * 3. 단계벌로 분석된 결과를 종합하여 최종 전달
     */
    @Override
    public Flux<UserChatResponse> getChainOfThoughtResponse(UserChatRequest request) {
        return Flux.create(sink -> {
            String userRequest = request.getRequest();
            LlmModel llmModel = request.getLlmModel();

            String thoughChainPrompt = String.format("""
                    다음은 사용자의 입력입니다.: "%s"
                    사용자에게 체계적으로 답변하기 위해 어떤 단계들이 필요할지 정리해주세요.
                    """, userRequest);

            String systemPrompt = """
                        아래처럼 List<String> answerList의 형태를 가지는 JSON FORMAT으로 응답해주세요
                        <JSONSCHEMA>
                            {
                                "answerList": ["",....]
                            }
                        </JSONSCHEMA>
                    """;

            LlmChatRequest llmChatRequest = new LlmChatRequest(thoughChainPrompt, systemPrompt, true, llmModel);

            LlmWebClientService llmWebClientService = llmWebClientServiceMap.get(request.getLlmModel().getLlmType());

            Mono<AnswerListResponse> stepMono = llmWebClientService.getChatCompletion(llmChatRequest)
                    .map(response -> {
                        String llmResponse = response.getLlmResponse();
                        log.info("llmResponse: {}", llmResponse);
                        String extractJsonString = ChatUtils.extractJsonString(llmResponse);

                        try {
                            return objectMapper.readValue(extractJsonString, AnswerListResponse.class);
                        } catch (JsonProcessingException e) {
                            throw new ErrorTypeException("[JsonParseError] json parse error: " + extractJsonString, CustomErrorType.LLM_RESPONSE_JSON_PARSE_ERROR);
                        }
                    })
                    .doOnNext(publishedData -> sink.next(new UserChatResponse("필요한 작업 단계 분석", publishedData.toString())));

            Flux<String> stepFlux = stepMono.flatMapMany(step -> Flux.fromIterable(step.getAnswerList()));

            Flux<String> completedStep = stepFlux.flatMapSequential(step -> {
                String stepRequestPrompt = String.format("""
                        다음은 사용자의 입력입니다: %s
                                                
                        사용자의 요구를 다음 단계에 따라 분석해주세요: %s
                        """, userRequest, step);

                return llmWebClientService.getChatCompletionWithCatchException(
                                new LlmChatRequest(stepRequestPrompt, "", false, llmModel))
                        .map(LlmChatResponse::getLlmResponse);
            })
            .doOnNext(publish -> sink.next(new UserChatResponse("단계별 분석", publish)));

            Mono<String> finalAnswerMono = completedStep.collectList().flatMap(stepList -> {
                String concatStep = String.join("\n", stepList);
                String finalAnswerPrompt = String.format("""
                            다음은 사용자의 입력입니다: %s
                            아래 사항들을 참고, 분석하여 사용자의 입력에 대한 최종 답변을 해주세요.
                        """, userRequest, concatStep);

                return llmWebClientService.getChatCompletionWithCatchException(new LlmChatRequest(finalAnswerPrompt, "", false, llmModel))
                        .map(LlmChatResponse::getLlmResponse);
            });

            finalAnswerMono.subscribe(finalAnswer -> {
                sink.next(new UserChatResponse("최종 응답", finalAnswer));
                sink.complete();
            }, error -> {
                log.error("[COT] cot response error", error);
                sink.error(error);
            });
        });
    }
}










