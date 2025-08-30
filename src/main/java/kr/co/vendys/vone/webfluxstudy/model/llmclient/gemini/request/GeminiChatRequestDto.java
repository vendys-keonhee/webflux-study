package kr.co.vendys.vone.webfluxstudy.model.llmclient.gemini.request;

import java.util.List;

import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatRequest;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.gemini.GeminiMessageRole;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.gemini.response.GeminiContent;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.gemini.response.GeminiPart;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class GeminiChatRequestDto {

    private List<GeminiContent> contents;

    private GeminiContent systemInstruction;

    private GeminiGenerationConfigDto generationConfig;

    public GeminiChatRequestDto(LlmChatRequest llmChatRequest) {
        if(llmChatRequest.isUseJson()) this.generationConfig = new GeminiGenerationConfigDto();

        this.contents = List.of(new GeminiContent(List.of(new GeminiPart(llmChatRequest.getUserRequest())), GeminiMessageRole.USER));
        this.systemInstruction = new GeminiContent(List.of(new GeminiPart(llmChatRequest.getSystemPrompt())));
    }
}
