package kr.co.vendys.vone.webfluxstudy.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
@Slf4j
public class ReactiveProgrammingExampleController {

    @GetMapping("/reactive/onenine/list222")
    public Mono<List<Integer>> produce222() {

        Mono<List<Integer>> mono = Mono.fromCallable(() -> {
            List<Integer> sink = new ArrayList<>();

            System.out.println("current thread: " + Thread.currentThread().getName());

            for (int i = 1; i <= 9; i++) {

                System.out.println("i = " + i);

                try {

                    Thread.sleep(500);
                } catch (InterruptedException e) {

                }

                sink.add(i);
            }

            return sink;
        }).subscribeOn(Schedulers.boundedElastic());

        System.out.println("current thread: " + Thread.currentThread().getName());
        System.out.println("Netty Event Loop Thread로 복귀!");

        return mono;
    }


    @GetMapping("/reactive/onenine/list111")
    public Mono<List<Integer>> produce111() {

        return Mono.fromCallable(() -> {
            List<Integer> sink = new ArrayList<>();

            for (int i = 1; i <= 9; i++) {
                try {

                    Thread.sleep(500);
                } catch (InterruptedException e) {

                }

                sink.add(i);
            }

            return sink;
        }).subscribeOn(Schedulers.boundedElastic());
    }

    // 1~9까지 출력
    @GetMapping("/reactive/onenine/list")
    public Mono<List<Integer>> produce() {
        log.info("현재 처리하고 있는 Thread: {}", Thread.currentThread().getName());
        List<Integer> sink = new ArrayList<>();

        for (int i = 1; i <= 9; i++) {
            try {
                log.info("현재 처리하고 있는 Thread: {}", Thread.currentThread().getName());

                Thread.sleep(500);
            } catch (InterruptedException e) {

            }

            sink.add(i);
        }

        return Mono.just(sink);
    }

    @GetMapping("/reactive/onenine/list2")
    public Flux<Integer> produce2() {
        log.info("현재 처리하고 있는 Thread: {}", Thread.currentThread().getName());
        Flux<Integer> flux = Flux.<Integer>create(sink -> {
            for (int i = 1; i <= 9; i++) {
                try {
                    log.info("현재 처리하고 있는 Thread: {}", Thread.currentThread().getName());
                    // reactor-http-nio-x -> 얘가 블로킹 되지 않게 해야함

                    Thread.sleep(500);
                } catch (InterruptedException e) {

                }

                sink.next(i);
            }

            sink.complete();
        }).subscribeOn(Schedulers.boundedElastic());

        return flux;
    }

}
















