package kr.co.vendys.vone.webfluxstudy.service.facade;

import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

import kr.co.vendys.vone.webfluxstudy.model.facade.FacadeAvailableModel;
import kr.co.vendys.vone.webfluxstudy.model.facade.FacadeHomeResponseDto;
import kr.co.vendys.vone.webfluxstudy.model.llmclient.LlmModel;
import reactor.core.publisher.Mono;

@Service
public class FacadeServiceImpl implements FacadeService {

    @Override
    public Mono<FacadeHomeResponseDto> getFacadeHomeResponseDto() {
        return Mono.fromCallable(() -> {
            List<FacadeAvailableModel> availableModels = Arrays.stream(LlmModel.values())
                    .map(model -> new FacadeAvailableModel(model.name(), model.getCode())).toList();

            return new FacadeHomeResponseDto(availableModels);
        });
    }
}
