package com.example;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        Mono<String> mono = Mono.just("Hello Reactive World, this is 'just' operator");
        mono.subscribe(data -> System.out.println("Received: " + data), error -> System.err.println("Error: " + error),
                () -> System.out.println("Completed"));

        Flux<Integer> flux= Flux.just(1,2,3,4).map(data -> data*2);
        flux.subscribe(data -> System.out.println("Received: " + data), error -> System.err.println("Error: " + error),
                () -> System.out.println("Completed"));
    }
}
