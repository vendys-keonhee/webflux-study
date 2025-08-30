package kr.co.vendys.vone.webfluxstudy.model.llmclient;

import java.util.Optional;

import kr.co.vendys.vone.webfluxstudy.exception.CommonError;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.gemini.response.GeminiChatResponseDto;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.gpt.response.GptChatResponseDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LlmChatResponse {

    private String title;

    private String llmResponse;

    private CommonError error;

    public boolean isValid() {
        return Optional.ofNullable(error).isEmpty();
    }

    public LlmChatResponse(String title, String llmResponse) {
        this.title = title;
        this.llmResponse = llmResponse;
    }

    public LlmChatResponse(String llmResponse) {
        this.llmResponse = llmResponse;
    }

    public LlmChatResponse(CommonError error) {
        log.error("[LlmResponseError] LlmResponseError: {}", error);
        this.error = error;
    }

    public LlmChatResponse(CommonError error, Throwable ex) {
        log.error("[LlmResponseError] LlmResponseError: {}", error, ex);
        this.error = error;
    }

    public LlmChatResponse(GptChatResponseDto dto) {
        this.llmResponse = dto.getSingleChoice().getMessage().getContent();
    }

    public static LlmChatResponse getLlmChatResponseDtoFromStream(GptChatResponseDto dto) {
        return new LlmChatResponse(dto.getSingleChoice().getDelta().getContent());
    }

    public LlmChatResponse(GeminiChatResponseDto dto) {
        this.llmResponse = dto.getSingleText();
    }



}
