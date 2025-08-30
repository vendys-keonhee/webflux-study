package kr.co.vendys.vone.webfluxstudy.model.llmclient.gpt.request;

import kr.co.vendys.vone.webfluxstudy.model.llmclient.gpt.GptMessageRole;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class GptCompletionRequestDto {

    private String content;

    private GptMessageRole role;

}
