package kr.co.vendys.vone.webfluxstudy.service.llmclient;


import java.util.Optional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import kr.co.vendys.vone.webfluxstudy.exception.CustomErrorType;
import kr.co.vendys.vone.webfluxstudy.exception.ErrorTypeException;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatRequest;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatResponse;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmType;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.gpt.request.GptChatRequestDto;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.gpt.response.GptChatResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class GptWebClientService implements LlmWebClientService {

    private final WebClient webClient;

    @Value("${llm.gpt.key}")
    private String gptKey;

    @Override
    public Mono<LlmChatResponse> getChatCompletion(LlmChatRequest llmChatRequest) {
        GptChatRequestDto request = new GptChatRequestDto(llmChatRequest);

        return webClient
                .post()
                .uri("https://api.openai.com/v1/chat/completions")
                .header("Authorization", "Bearer " + gptKey)
                .bodyValue(request)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (clientResponse -> {
                    return clientResponse.bodyToMono(String.class).flatMap(body -> {
                        log.error("Error Response: {}", body);

                        return Mono.error(new ErrorTypeException("API 요청 실패: " + body, CustomErrorType.GPT_RESPONSE_ERROR));
                    });
                }))
                .bodyToMono(GptChatResponseDto.class)
                .map(LlmChatResponse::new);
    }

    @Override
    public LlmType getLlmType() {
        return LlmType.GPT;
    }

    @Override
    public Flux<LlmChatResponse> getChatCompletionStream(LlmChatRequest llmChatRequest) {
        GptChatRequestDto request = new GptChatRequestDto(llmChatRequest);

        request.setStream(true);

        return webClient
                .post()
                .uri("https://api.openai.com/v1/chat/completions")
                .header("Authorization", "Bearer " + gptKey)
                .bodyValue(request)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (clientResponse -> {
                    return clientResponse.bodyToMono(String.class).flatMap(body -> {
                        log.error("Error Response: {}", body);

                        return Mono.error(new ErrorTypeException("API 요청 실패: " + body, CustomErrorType.GPT_RESPONSE_ERROR));
                    });
                }))
                .bodyToFlux(GptChatResponseDto.class)
                .takeWhile(response -> Optional.ofNullable(response.getSingleChoice().getFinishReason()).isEmpty())
                .map(LlmChatResponse::getLlmChatResponseDtoFromStream);
    }
}



















