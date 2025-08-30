package kr.co.vendys.vone.webfluxstudy.chapter1;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.IntStream;
import org.springframework.boot.test.context.SpringBootTest;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;

@SpringBootTest
public class FunctionalProgrammingTest {

    @Test
    public void produce() {
        List<Integer> sink = new ArrayList<>();

        for (int i = 1; i <= 9; i++) {
            sink.add(i);
        }

        sink = map(sink, data -> data * 4);

        sink = filter(sink, data -> data % 4 == 0);

        forEach(sink, data -> System.out.println(data));
    }

    @Test
    public void produce2() {
        IntStream.rangeClosed(1, 9).boxed()
                .map(data -> data * 4)
                .filter(data -> data % 4 == 0)
                .forEach(data -> System.out.println(data));
    }

    /**
     * 전달하는건 함수 덩어리.
     * 어디선가 구독해야 실행이 된다.
     */
    @Test
    public void produce3() {
        // 구독을 해야 실행됨.
        Flux<Integer> flux = Flux.create(sink -> {
            for (int i = 1; i <= 9; i++) {
                sink.next(i);
            }

            sink.complete();
        });

        flux.subscribe(data -> System.out.println("WebFlux가 구독중!!" + data));

        System.out.println("Netty 이벤트 루프로 스레드 복귀!!!");
    }

    @Test
    public void produce4() {
        Flux.fromIterable(IntStream.rangeClosed(1, 9).boxed().toList())
                .map(data -> data * 4) // operator 대부분이 stream과 유사하게 동작한다.
                .filter(data -> data % 4 == 0)
                .subscribe(data -> System.out.println(data));
    }

    public List<Integer> map(List<Integer> sink, Function<Integer, Integer> function) {
        List<Integer> newSink = new ArrayList<>();

        for (int i = 0; i < sink.size(); i++) {
            newSink.add(function.apply(sink.get(i)));
        }

        return newSink;
    }

    public List<Integer> filter(List<Integer> sink, Function<Integer, Boolean> predicate) {
        List<Integer> newSink = new ArrayList<>();

        for (int i = 0; i < sink.size(); i++) {
            if(predicate.apply(sink.get(i))) {
                newSink.add(sink.get(i));
            }
        }

        return newSink;
    }

    public void forEach(List<Integer> sink, Consumer<Integer> consumer) {
        for (int i = 0; i < sink.size(); i++) {
            consumer.accept(sink.get(i));
        }
    }
}
















