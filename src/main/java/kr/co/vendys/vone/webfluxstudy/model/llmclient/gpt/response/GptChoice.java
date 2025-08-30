package kr.co.vendys.vone.webfluxstudy.model.llmclient.gpt.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class GptChoice {

    @JsonProperty("finish_reason")
    private String finishReason;

    private GptResponseMessageDto message;

    private GptResponseMessageDto delta;

}
