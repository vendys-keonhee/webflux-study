package kr.co.vendys.vone.webfluxstudy.model.llmclient.gemini.response;

import java.util.List;

import kr.co.vendys.vone.webfluxstudy.model.llmclient.gemini.GeminiMessageRole;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class GeminiContent {

    private List<GeminiPart> parts;

    private GeminiMessageRole role;

    public GeminiContent(List<GeminiPart> parts) {
        this.parts = parts;
    }
}
