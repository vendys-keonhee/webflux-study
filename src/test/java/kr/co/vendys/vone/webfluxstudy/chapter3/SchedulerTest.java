package kr.co.vendys.vone.webfluxstudy.chapter3;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

public class SchedulerTest {

    @Test
    void test1() {
        Mono<Integer> mono = Mono.just(2)
                .map(data -> {
                    System.out.println("Map Thread Name: " + Thread.currentThread().getName());

                    return data * 2;
                })
                .publishOn(Schedulers.parallel())
                .filter(data -> {
                    System.out.println("Map Thread Name: " + Thread.currentThread().getName());

                    return data % 4 == 0;
                })
                .subscribeOn(Schedulers.boundedElastic());

        mono.subscribe(data -> System.out.println("mono 구독: " + data));
    }


}
