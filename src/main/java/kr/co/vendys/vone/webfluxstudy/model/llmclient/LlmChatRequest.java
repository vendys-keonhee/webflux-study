package kr.co.vendys.vone.webfluxstudy.model.llmclient;

import java.io.Serial;
import java.io.Serializable;

import kr.co.vendys.vone.webfluxstudy.model.user.chat.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class LlmChatRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 98204076070755814L;

    private String userRequest;

    private String systemPrompt;

    private boolean useJson;

    private LlmModel llmModel;

    public LlmChatRequest(UserChatRequest userChatRequest, String systemPrompt) {
        this.userRequest = userChatRequest.getRequest();
        this.llmModel = userChatRequest.getLlmModel();
        this.systemPrompt = systemPrompt;
    }
}
