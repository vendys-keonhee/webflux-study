package kr.co.vendys.vone.webfluxstudy.chapter3;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class BasicMonoOperatorTest {

    // just, empty
    @Test
    void test1() {
        Mono.just(1).subscribe(data -> System.out.println("data = " + data));

        Mono.empty().subscribe(data -> System.out.println("empty data = " + data));
    }

    /**
     * 함수로시작
     * fromCallable, defer
     * fromCallable -> 동기적인 객체를 반환할 때 사용 ex) 기존 MVC API를 WebFlux로 refactoring 할 때
     *              -> 혹은 블로킹이 발생하는 라이브러리를 사용할 때
     * defer -> Mono를 반환하고 싶을 때 사용
     */
    @Test
    void test2() {
        Mono<String> monoFromCallable = Mono.fromCallable(() -> {
            // 로직 실행한 후 String을 반환.

            return "안녕";
        });

        Mono<String> monoFromDefer = Mono.defer(() -> {
            return Mono.just("안녕");
        });

    }

    /**
     * Mono의 흐름 시작 방법
     * 1. 데이터로부터 시작 -> 일반적인 경우 just / 특이한 상황 empty (Optional.empty())
     * 2. 함수로부터 시작 -> 동기적인 객체를 Mono로 반환하고 싶을 때 fromCallable / 코드의 흐름을 Mono안에서 관리하면서 Mono를 반환하고 싶을 때
     */

    // 흐름 시작 / 데이터 가공 / 구독 -> 이 흐름으로 대부분 로직 작성 가능

    /**
     * Mono -> Flux 전환 시
     * flatMapMany 사용
     */
    @Test
    void test3() {
        Mono<Integer> one = Mono.just(1);

        Flux<Integer> flux = one.flatMapMany(data -> {
            return Flux.just(data, data + 1, data + 2);
        });

        flux.subscribe(data -> System.out.println(data));
    }
}









































