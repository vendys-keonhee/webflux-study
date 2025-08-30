package kr.co.vendys.vone.webfluxstudy.model.user.chat;

import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserChatRequest {

    private String request;

    private LlmModel llmModel;

}
