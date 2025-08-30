package kr.co.vendys.vone.webfluxstudy.service.llmclient;

import kr.co.vendys.vone.webfluxstudy.exception.CommonError;
import kr.co.vendys.vone.webfluxstudy.exception.ErrorTypeException;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatRequest;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatResponse;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmType;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * 다형성
 * 원하는 WebClient 구현체를 자유롭게 선택해서 사용할 수 있음.
 */
public interface LlmWebClientService {

    default Mono<LlmChatResponse> getChatCompletionWithCatchException(LlmChatRequest request) {
        return getChatCompletion(request)
                .onErrorResume(exception -> {
                    if(exception instanceof ErrorTypeException ex) {
                        CommonError commonError = new CommonError(ex.getErrorType().getCode(), ex.getMessage());

                        return Mono.just(new LlmChatResponse(commonError, ex));
                    }else {
                        CommonError commonError = new CommonError("500", exception.getMessage());

                        return Mono.just(new LlmChatResponse(commonError, exception));
                    }
                });
    }

    Mono<LlmChatResponse> getChatCompletion(LlmChatRequest llmChatRequest);

    LlmType getLlmType();

    Flux<LlmChatResponse> getChatCompletionStream(LlmChatRequest llmChatRequest);

}
