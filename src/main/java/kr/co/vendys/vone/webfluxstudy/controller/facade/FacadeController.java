package kr.co.vendys.vone.webfluxstudy.controller.facade;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.co.vendys.vone.webfluxstudy.model.facade.FacadeHomeResponseDto;
import kr.co.vendys.vone.webfluxstudy.service.facade.FacadeService;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class FacadeController {

    private final FacadeService facadeService;

    @PostMapping("/facade/home")
    public Mono<FacadeHomeResponseDto> getFacadeHomeResponseDto() {
        return facadeService.getFacadeHomeResponseDto();
    }

}
