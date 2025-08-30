package kr.co.vendys.vone.webfluxstudy.chapter1;

import org.springframework.boot.test.context.SpringBootTest;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

@SpringBootTest
public class SubscriberPublisherAsyncTest {

    @Test
    void test0() {
        Flux<Integer> flux = Flux.<Integer>create(sink -> {
            for (int i = 1; i <= 9; i++) {

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {

                }

                sink.next(i);
            }

            sink.complete();
        });



        flux.subscribe(data -> {
            System.out.println("WebFlux가 구독!!! " + data);
        });

        System.out.println("Netty 이벤트 루프로 스레드 복귀");
    }

    @Test
    void test1() {
        Flux<Integer> flux = Flux.<Integer>create(sink -> {
            for (int i = 1; i <= 9; i++) {

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {

                }

                sink.next(i);
            }

            sink.complete();
        }).subscribeOn(Schedulers.boundedElastic());



        flux.subscribe(data -> {
            System.out.println("처리 되고 있는 Thread: " + Thread.currentThread().getName());
            System.out.println("WebFlux가 구독!!! " + data);
        });

        System.out.println("Netty 이벤트 루프로 스레드 복귀");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {

        }
    }


}















