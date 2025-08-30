package kr.co.vendys.vone.webfluxstudy.config;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmType;
import kr.co.vendys.vone.webfluxstudy.service.llmclient.LlmWebClientService;

@Configuration
public class CommonConfig {

    @Bean
    public Map<LlmType, LlmWebClientService> getLlmWebClientServiceMap(List<LlmWebClientService> llmWebClientServices) {
        return llmWebClientServices.stream()
                .collect(Collectors.toMap(LlmWebClientService::getLlmType, Function.identity()));
    }

}
