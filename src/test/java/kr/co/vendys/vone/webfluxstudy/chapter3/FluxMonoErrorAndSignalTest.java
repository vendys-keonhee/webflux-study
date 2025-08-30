package kr.co.vendys.vone.webfluxstudy.chapter3;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class FluxMonoErrorAndSignalTest {


    @Test
    void test0() {
        Flux.just(1, 2, 3, 4)
                .doOnNext(publish -> System.out.println("publish: " + publish)) // 방출 되는 데이터
                .doOnComplete(() -> System.out.println("stream finish")) // 스트림이 완료되었을 때
                .doOnError(ex -> System.out.println("ex: " + ex)) // 에러 시그널을 포착
                .subscribe(data -> System.out.println("data: " + data));
    }

    @Test
    void test1() {
        Flux.just(1, 2, 3, 4)
                .map(data -> {
                    if(data == 3) throw new RuntimeException();

                    return data * 2;
                })
                // .onErrorMap()
                // .onErrorReturn()
                // .onErrorComplete()
                .subscribe(data -> System.out.println("data: " + data));
    }

    @Test
    void test2() {
        Flux.just(1, 2, 3, 4)
                .flatMap(data -> {
                    if(data != 3) {
                        return Mono.just(data);
                    }else {
                        return Mono.error(new RuntimeException());
                    }
                })
                .subscribe(data -> System.out.println("data: " + data));
    }

}
































