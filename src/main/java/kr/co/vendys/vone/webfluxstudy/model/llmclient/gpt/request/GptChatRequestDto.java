package kr.co.vendys.vone.webfluxstudy.model.llmclient.gpt.request;

import java.util.List;

import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatRequest;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmModel;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.gpt.GptMessageRole;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class GptChatRequestDto {

    private List<GptCompletionRequestDto> messages;

    private LlmModel model;

    private Boolean stream;

    private GptResponseFormat response_format;


    public GptChatRequestDto(LlmChatRequest request) {
        if(request.isUseJson()) {
            this.response_format = new GptResponseFormat("json_object");
        }

        this.messages = List.of(
                new GptCompletionRequestDto(request.getSystemPrompt(), GptMessageRole.SYSTEM),
                new GptCompletionRequestDto(request.getUserRequest(), GptMessageRole.USER)
        );

        this.model = request.getLlmModel();
    }

}
