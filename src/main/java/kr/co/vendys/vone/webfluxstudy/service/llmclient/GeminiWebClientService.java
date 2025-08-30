package kr.co.vendys.vone.webfluxstudy.service.llmclient;

import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import kr.co.vendys.vone.webfluxstudy.exception.CustomErrorType;
import kr.co.vendys.vone.webfluxstudy.exception.ErrorTypeException;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatRequest;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatResponse;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmType;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.gemini.request.GeminiChatRequestDto;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.gemini.response.GeminiChatResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class GeminiWebClientService implements LlmWebClientService {

    private final WebClient webClient;

    @Value("${llm.gemini.key}")
    private String geminiApiKey;

    @Override
    public Mono<LlmChatResponse> getChatCompletion(LlmChatRequest llmChatRequest) {
        GeminiChatRequestDto geminiChatRequestDto = new GeminiChatRequestDto(llmChatRequest);

        return webClient.post()
                .uri("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=" + geminiApiKey)
                .bodyValue(geminiChatRequestDto)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, clientResponse -> {
                    return clientResponse.bodyToMono(String.class).flatMap(body -> {
                        log.error("Error Response: {}", body);

                        return Mono.error(new ErrorTypeException("API 요청 실패: " + body, CustomErrorType.GEMINI_RESPONSE_ERROR));
                    });
                })
                .bodyToMono(GeminiChatResponseDto.class)
                .map(LlmChatResponse::new)
                ;
    }

    @Override
    public LlmType getLlmType() {
        return LlmType.GEMINI;
    }

    @Override
    public Flux<LlmChatResponse> getChatCompletionStream(LlmChatRequest llmChatRequest) {
        GeminiChatRequestDto geminiChatRequestDto = new GeminiChatRequestDto(llmChatRequest);

        AtomicInteger counter = new AtomicInteger(0);

        return webClient.post()
                .uri("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:streamGenerateContent?key=" + geminiApiKey)
                .bodyValue(geminiChatRequestDto)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, clientResponse -> {
                    return clientResponse.bodyToMono(String.class).flatMap(body -> {
                        log.error("Error Response: {}", body);

                        return Mono.error(new ErrorTypeException("API 요청 실패: " + body, CustomErrorType.GEMINI_RESPONSE_ERROR));
                    });
                })
                .bodyToFlux(GeminiChatResponseDto.class)
                .map(LlmChatResponse::new);
    }
}








