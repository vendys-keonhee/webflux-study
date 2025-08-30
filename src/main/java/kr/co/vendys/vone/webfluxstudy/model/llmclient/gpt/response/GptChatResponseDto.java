package kr.co.vendys.vone.webfluxstudy.model.llmclient.gpt.response;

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
public class GptChatResponseDto {

    private List<GptChoice> choices;

    public GptChoice getSingleChoice() {
        return choices.stream().findFirst().orElseThrow(() -> new ErrorTypeException("[GptResponse] There is no choices", CustomErrorType.GPT_RESPONSE_ERROR));
    }

}
