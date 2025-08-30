package kr.co.vendys.vone.webfluxstudy.controller.user.chat;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import kr.co.vendys.vone.webfluxstudy.model.user.chat.UserChatRequest;
import kr.co.vendys.vone.webfluxstudy.model.user.chat.UserChatResponse;
import kr.co.vendys.vone.webfluxstudy.service.chat.ChainOfThoughtService;
import kr.co.vendys.vone.webfluxstudy.service.chat.UserChatService;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class UserChatController {

    private final UserChatService userChatService;

    private final ChainOfThoughtService chainOfThoughtService;

    @PostMapping("/chat/oneshot")
    public Mono<UserChatResponse> oneShotChat(@RequestBody UserChatRequest request) {
        return userChatService.oneShotChat(request);
    }

    @PostMapping("/chat/oneshot/stream")
    public Flux<UserChatResponse> oneShotChatStream(@RequestBody UserChatRequest request) {
        return userChatService.oneShotChatStream(request);
    }

    @PostMapping("/chat/cot")
    public Flux<UserChatResponse> chainOfThought(@RequestBody UserChatRequest request) {
        return chainOfThoughtService.getChainOfThoughtResponse(request);
    }
}












