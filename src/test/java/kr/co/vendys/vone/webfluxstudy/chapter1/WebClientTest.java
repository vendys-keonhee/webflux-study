package kr.co.vendys.vone.webfluxstudy.chapter1;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.reactive.function.client.WebClient;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

@SpringBootTest
public class WebClientTest {

    private WebClient webClient = WebClient.builder().build();

    @Test
    public void test1() {
        Flux<Integer> flux = webClient.get()
                        .uri("http://localhost:9999/reactive/onenine/list2")
                                .retrieve()
                                        .bodyToFlux(Integer.class);


        flux.subscribe(data -> {
            System.out.println("처리 되고 있는 Thread: " + Thread.currentThread().getName());
            System.out.println("WebFlux가 구독!!! " + data);
        });

        System.out.println("Netty 이벤트 루프로 스레드 복귀" + Thread.currentThread().getName());

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {

        }
    }

}
