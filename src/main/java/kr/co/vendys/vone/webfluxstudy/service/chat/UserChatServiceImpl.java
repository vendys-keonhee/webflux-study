package kr.co.vendys.vone.webfluxstudy.service.chat;

import java.util.Map;
import org.springframework.stereotype.Service;

import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatRequest;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmChatResponse;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmType;
import kr.co.vendys.vone.webfluxstudy.model.user.chat.UserChatRequest;
import kr.co.vendys.vone.webfluxstudy.model.user.chat.UserChatResponse;
import kr.co.vendys.vone.webfluxstudy.service.llmclient.LlmWebClientService;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserChatServiceImpl implements UserChatService {

    private final Map<LlmType, LlmWebClientService> llmWebClientServiceMap;

    @Override
    public Mono<UserChatResponse> oneShotChat(UserChatRequest request) {
        LlmChatRequest llmChatRequest = new LlmChatRequest(request, "요청에 적절히 응답해주세요.");

        Mono<LlmChatResponse> mono = llmWebClientServiceMap.get(request.getLlmModel().getLlmType()).getChatCompletion(llmChatRequest);

        return mono.map(UserChatResponse::new);
    }

    @Override
    public Flux<UserChatResponse> oneShotChatStream(UserChatRequest request) {
        LlmChatRequest llmChatRequest = new LlmChatRequest(request, "요청에 적절히 응답해주세요.");

        Flux<LlmChatResponse> flux = llmWebClientServiceMap.get(request.getLlmModel().getLlmType()).getChatCompletionStream(llmChatRequest);

        return flux.map(UserChatResponse::new);
    }
}
