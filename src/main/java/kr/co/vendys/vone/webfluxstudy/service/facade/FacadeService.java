package kr.co.vendys.vone.webfluxstudy.service.facade;

import kr.co.vendys.vone.webfluxstudy.model.facade.FacadeHomeResponseDto;
import reactor.core.publisher.Mono;

public interface FacadeService {

    Mono<FacadeHomeResponseDto> getFacadeHomeResponseDto();

}
