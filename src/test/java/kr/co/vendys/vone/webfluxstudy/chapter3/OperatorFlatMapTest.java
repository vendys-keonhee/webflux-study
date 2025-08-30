package kr.co.vendys.vone.webfluxstudy.chapter3;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

public class OperatorFlatMapTest {

    /*
        Mono<Mono<T>> -> Mono<T>
        Mono<Flux<T>> -> Flux<T>
        Flux<Mono<T>> -> Flux<T>
     */

    /**
     * Mono -> Flux 전환 시
     * flatMapMany 사용
     */
    @Test
    void test0() {
        Mono<Integer> one = Mono.just(1);

        Flux<Integer> flux = one.flatMapMany(data -> {
            return Flux.just(data, data + 1, data + 2);
        });

        flux.subscribe(data -> System.out.println(data));
    }

    @Test
    void ttt() {

        Flux<String> flatMapSequential = Flux.just(
                        callWebClient("1단계 - 문제 이해하기", 1500),
                        callWebClient("2단계 - 문제 단계벌로 들어가기", 1000),
                        callWebClient("3단계 - 최종 응답", 500)
                )
                .flatMapSequential(mono -> mono);

        flatMapSequential.subscribe(data -> System.out.println("data = " + data));

        try {
            Thread.sleep(10000);
        }catch (Exception e) {

        }
    }

    /**
     * concat, concatMap은 사용하지 말자
     */
    @Test
    void test1() {
        Flux<String> flatMap1 = Flux.just(
                        callWebClient("1단계 - 문제 이해하기", 1500),
                        callWebClient("2단계 - 문제 단계벌로 들어가기", 1000),
                        callWebClient("3단계 - 최종 응답", 500)
                )
                .flatMap(mono -> mono); // 순서 보장 X

        flatMap1.subscribe(data -> System.out.println("data = " + data));

        Flux<String> flatMap2 = Flux.just(
                        callWebClient("1단계 - 문제 이해하기", 1500),
                        callWebClient("2단계 - 문제 단계벌로 들어가기", 1000),
                        callWebClient("3단계 - 최종 응답", 500)
                )
                .flatMapSequential(mono -> mono); // 순서 보장

        flatMap2.subscribe(data -> System.out.println("data sequencer = " + data));

        Flux<String> flatMap3 = Flux.merge(
                        callWebClient("1단계 - 문제 이해하기", 1500),
                        callWebClient("2단계 - 문제 단계벌로 들어가기", 1000),
                        callWebClient("3단계 - 최종 응답", 500)
                );

        flatMap3.subscribe(data -> System.out.println("data merge" + data));

        Flux<String> flatMap4 = Flux.mergeSequential(
                callWebClient("1단계 - 문제 이해하기", 1500),
                callWebClient("2단계 - 문제 단계벌로 들어가기", 1000),
                callWebClient("3단계 - 최종 응답", 500)
        );

        flatMap4.subscribe(data -> System.out.println("data merge sequencer" + data));

        try {
            Thread.sleep(10000);
        }catch (Exception e) {

        }
    }


    public Mono<String> callWebClient(String request, long delay) {
        return Mono.defer(() -> {

            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                return Mono.empty();
            }

            return Mono.just(request + " -> delay: " + delay);
        }).subscribeOn(Schedulers.boundedElastic());
    }

    /*
        Flux<Mono<T>>
        Mono<Mono<T>>
            위 구조 안에 있는 Mono는 flatMap, merge로 벗겨낼 수 있다.
            flatMap, merge는 순서를 보장하지 않으나, 숭서 보장이 필요하면 sequential를 사용하자.

        Mono<Flux<T>>
            flatMapMany를 사용해 벗겨낼 수 있다. flatMapMany를는 순서가 보장된다.

        Flux<Flux<T>>
            collectList --> Flux<Mono<List<T>>> --> Flux<List<T>> 이렇게 이중 배열을 유지하면서 벗겨낼 수 있음.


     */

}



















