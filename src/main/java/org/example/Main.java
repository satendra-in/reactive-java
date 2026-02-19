package org.example;

import java.io.IOException;
import java.util.*;
import java.util.stream.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //add comments everywhere
    static void main() throws IOException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IO.println(String.format("Hello and welcome to reactive java!"));
        ReactiveSource.fluxNumbers()
                .filter(number -> number % 2 == 0)
                .map(number -> number * number)
                .buffer(2)
                .take(2)
                .subscribe(
                    number -> System.out.println(number),
                    error -> System.err.println("Error: " + error.getMessage()),
                    () -> System.out.println("Completed emitting numbers.")
                );

        ReactiveSource.fluxUsers().subscribe(
                System.out::println,
                error -> System.err.println("Error: " + error.getMessage()),
                () -> System.out.println("Completed emitting users.")
        );

        ReactiveSource.monoNumber().subscribe(
                number -> System.out.println("Mono Number: " + number),
                error -> System.err.println("Error: " + error.getMessage()),
                () -> System.out.println("Completed emitting mono number.")
        );

        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<String> names = Arrays.asList("Sam", "John", "Alex", "Bob");
        Stream<Integer> integerStream = nums.stream().filter(c -> c % 2 == 0);

//        System.out.println("Press any key");
        System.out.print("");
        System.in.read();
    }
}
