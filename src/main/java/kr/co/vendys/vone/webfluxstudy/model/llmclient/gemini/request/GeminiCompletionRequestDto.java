package kr.co.vendys.vone.webfluxstudy.model.llmclient.gemini.request;

import kr.co.vendys.vone.webfluxstudy.model.llmclient.gemini.GeminiMessageRole;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class GeminiCompletionRequestDto {

    private String content;

    private GeminiMessageRole role;

    public GeminiCompletionRequestDto(String content) {
        this.content = content;
    }
}
