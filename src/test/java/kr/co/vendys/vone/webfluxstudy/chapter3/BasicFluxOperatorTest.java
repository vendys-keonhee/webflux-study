package kr.co.vendys.vone.webfluxstudy.chapter3;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.FluxSink;
import reactor.core.publisher.Mono;
import reactor.util.context.Context;

public class BasicFluxOperatorTest {

    /**
     * Flux
     * 데이터: just, empty, from* 시리즈
     * 함수: defer, create
     */

    @Test
    void test1() {
        Flux.just(1, 2, 3, 4).subscribe(data -> System.out.println("data = " + data));

        Flux.empty().subscribe(data -> System.out.println("data = " + data));

        List<Integer> basicList = List.of(1, 2, 3, 4);

        Flux.fromIterable(basicList).subscribe(data -> System.out.println("data from iterable = " + data));


    }

    /**
     * Flux defer -> 안에서 Flux 객체를 줘야함
     * Flux create -> 안에서 동기적인 객체를 반환해줘야 한다.
     */

    @Test
    void test2() {
        Flux.defer(() -> {
            return Flux.just(1, 2, 3, 4);
        }).subscribe(data -> System.out.println("data from defer = " + data));

        Flux.create(sink -> {
            sink.next(1);
            sink.next(2);
            sink.next(3);

            sink.complete();
        }).subscribe(data -> System.out.println("data from sink = " + data));
    }

    @Test
    void test3() {

        Flux.<String>create(sink -> {
            AtomicInteger counter = new AtomicInteger(0);

            recursive(sink);
        })
                .contextWrite(Context.of("counter", new AtomicInteger(0)))
                .subscribe(data -> System.out.println("data = " + data));

    }

    public void recursive(FluxSink<String> sink) {
        AtomicInteger counter = sink.contextView().get("counter");

        if(counter.incrementAndGet() < 10) {
            sink.next("sink count: " + counter);

            recursive(sink);
        }else {
            sink.complete();
        }
    }

    /**
     * Flux의 흐름 시작 방법
     * 1. 데이터로 부터: just empty from*시리즈
     * 2. 함수로 부터: defer (Flux객체를 return), create(동기적인 객체를 return - next)
     */

    @Test
    void test4() {
        // 1. 빈 함수로부터 시작 2. 데이터로 부터 시작
        Mono<List<Integer>> listMono = Flux.<Integer> just(1, 2, 3, 4, 5)
                .map(data -> data * 2)
                .filter(data -> data % 4 == 0)
                .collectList();

        listMono.subscribe(data -> System.out.println("Flux가 구독: " + data));
    }

    /**
     * Mono -> Flux 변환은 flatMapMany
     * Flux -> Mono 변환은 collectList
     */
}






















