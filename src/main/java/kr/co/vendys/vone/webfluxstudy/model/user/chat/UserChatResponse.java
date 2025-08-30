package kr.co.vendys.vone.webfluxstudy.model.user.chat;

import kr.co.vendys.vone.webfluxstudy.exception.CommonError;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserChatResponse {

    private String title;

    private String response;

    private CommonError error;

    public UserChatResponse(LlmChatResponse response) {
        this.title = response.getTitle();
        this.response = response.getLlmResponse();
        this.error = response.getError();
    }

    public UserChatResponse(String title, String response) {
        this.title = title;
        this.response = response;
    }
}

