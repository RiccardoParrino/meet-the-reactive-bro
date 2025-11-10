package com.parrino.riccardo.reactor;

import java.util.Arrays;
import java.util.List;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class Example {

    public static void main(String[] args) {
        SubscriberExample.subscribeOnNextOnErrorOnComplete();
    }

}

class FluxExample {

    public static void creatingFlux() {
        Flux<String> seq1 = Flux.just("foo", "bar", "foobar");
    }

    public static void creatingFluxFromIterable() {
        List<String> iterable = Arrays.asList("foo", "bar", "foobar");
        Flux<String> seq2 = Flux.fromIterable(iterable);
    }

}

class MonoExample {

    public static void monoData() {
        Mono<String> noData = Mono.empty();
    }

    public static void data() {
        Mono<String> data = Mono.just("foo");
    }

}

class SubscriberExample {

    // subscribe()
    public static void simpleSubscribe() {
        Flux<Integer> ints = Flux.range(1, 3);
        ints.subscribe();
    }

    // subscribe(Consumer<? super T> consumer)
    public static void subscribeOnNext() {
        Flux<Integer> ints = Flux.range(1, 10);
        ints.subscribe(System.out::println);
    }

    // subscribe(Consumer<? super T> consumer,
    // Consumer<? super Throwable> errorConsumer);
    public static void subscribeOnNextOnError() {
        // Publisher
        Flux<Integer> ints = Flux.range(1, 10).map(i -> {
            if (i <= 5)
                return i;
            else
                throw new RuntimeException("Example error! i: " + i);
        });

        // Subscriber
        ints.subscribe(
                i -> System.out.println(i),
                error -> System.out.println("Error: " + error));
    }

    // subscribe(Consumer<? super T> consumer,
    // Consumer<? super Throwable> errorConsumer,
    // Runnable completeConsumer);
    public static void subscribeOnNextOnErrorOnComplete() {
        Flux<Integer> ints = Flux.range(1, 4);
        ints.subscribe(
                i -> System.out.println(i), // on next
                error -> System.out.println("Error " + error), // on error
                () -> System.out.println("Done")); // on complete
    }

    // subscribe(Consumer<? super T> consumer,
    // Consumer<? super Throwable> errorConsumer,
    // Runnable completeConsumer,
    // Consumer<? super Subscription> subscriptionConsumer);

}