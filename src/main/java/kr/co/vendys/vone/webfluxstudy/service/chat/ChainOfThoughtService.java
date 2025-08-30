package kr.co.vendys.vone.webfluxstudy.service.chat;

import kr.co.vendys.vone.webfluxstudy.model.user.chat.UserChatRequest;
import kr.co.vendys.vone.webfluxstudy.model.user.chat.UserChatResponse;
import reactor.core.publisher.Flux;

public interface ChainOfThoughtService {

    Flux<UserChatResponse> getChainOfThoughtResponse(UserChatRequest request);

}
