package kr.co.vendys.vone.webfluxstudy.model.llmclient.gemini.response;

import java.util.List;

import kr.co.vendys.vone.webfluxstudy.exception.CustomErrorType;
import kr.co.vendys.vone.webfluxstudy.exception.ErrorTypeException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class GeminiChatResponseDto {

    private List<GeminiCandidate> candidates;

    public String getSingleText() {
        return candidates.stream()
                .findFirst()
                .flatMap(candidate -> candidate
                        .getContent()
                        .getParts()
                        .stream()
                        .findFirst()
                        .map(part -> part.getText()))
                .orElseThrow(() -> new ErrorTypeException("[GptResponse] There is no choices", CustomErrorType.GPT_RESPONSE_ERROR));
    }
}
