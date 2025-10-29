package africa.semicolon;

import java.util.List;
import java.util.stream.Collectors;

public class FlatMapImpl {
    public static void main(String[] args) {
        List<String> words = List.of("HELLO", "WORLD", "QWARTS");
        List<Integer> result = words.stream()
                .flatMap((word) -> word.chars().boxed())
                .toList();

        System.out.println(result);
    }
}
