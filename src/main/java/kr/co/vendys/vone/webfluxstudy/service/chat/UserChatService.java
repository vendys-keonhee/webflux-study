package kr.co.vendys.vone.webfluxstudy.service.chat;

import kr.co.vendys.vone.webfluxstudy.model.user.chat.UserChatRequest;
import kr.co.vendys.vone.webfluxstudy.model.user.chat.UserChatResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserChatService {

    Mono<UserChatResponse> oneShotChat(UserChatRequest request);

    Flux<UserChatResponse> oneShotChatStream(UserChatRequest request);
}
