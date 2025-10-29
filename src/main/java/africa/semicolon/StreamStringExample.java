package africa.semicolon;

import java.util.Arrays;
import java.util.List;

public class StreamStringExample {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("a","b","c","d","e","f","g","h","i");
        list.stream()
                .filter((String letter) -> letter.matches("[aeiou]"))
                .forEach((String letter) -> System.out.println(letter));
    }
    // This is for Filter and forEach
}
