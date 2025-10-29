package africa.semicolon;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamIntegerExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Stream<Integer> integerStream = numbers.stream();

        Stream<Integer> stream = Stream.of(10, 20, 30, 40, 50, 60, 70, 80, 90, 100);

//        stream.forEach(System.out::println);

        IntStream intStream = Arrays.stream(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});

        Stream.generate(()-> "Hello")
                .limit(10)
                .forEach(System.out::println);
    }
}
