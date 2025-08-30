package kr.co.vendys.vone.webfluxstudy.chapter2;

import org.springframework.boot.test.context.SpringBootTest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class BasicFluxMonoTest {

    @Test
    void test1() {
        // 1. 빈 함수로부터 시작 2. 데이터로 부터 시작
        Flux.<Integer>just(1, 2, 3, 4, 5)
                .map(data -> data * 2)
                .filter(data -> data % 4 == 0)
                .subscribe(data -> System.out.println("Flux가 구독: " + data));

        // 1. Just 데이터로부터 흐름 시작.
        // 2. map과 filter로 데이터 가공
        // 3. subscribe로 데이터 방출

        // Mono -> 0개 ~ 1개 데이터만 방출
        // Flux -> 0개 이상의 데이터 방출

        Mono.<Integer>just(2)
                .map(data -> data * 2)
                .filter(data -> data % 4 == 0)
                .subscribe(data -> System.out.println("Mono가 구독: " + data));
    }

    @Test
    void test2() {
        Mono<String> string = Mono.just("String");

        String block = string.block();

        System.out.println(block);
    }

}













