package org.example;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

public class ReactiveSource {

    // Generate a Mono of a single number
    public static Mono<Integer> monoNumber() {
        return Mono.just(42);
    }

    // Generate a Flux of numbers
    public static Flux<Integer> fluxNumbers() {
        return Flux.range(1, 10).delayElements(Duration.ofSeconds(1));
    }

    // Generate a Mono of a single User
    public static Mono<User> monoUser() {
        return Mono.just(new User(1, "John Doe", "john@example.com"));
    }

    // Generate a Flux of Users
    public static Flux<User> fluxUsers() {
        return Flux.fromArray(new User[]{
                new User(1, "John Doe", "john@example.com"),
                new User(2, "Jane Smith", "jane@example.com"),
                new User(3, "Bob Johnson", "bob@example.com"),
                new User(4, "Alice Williams", "alice@example.com"),
                new User(5, "Charlie Brown", "charlie@example.com")
        }).delayElements(Duration.ofSeconds(3));
    }

}
