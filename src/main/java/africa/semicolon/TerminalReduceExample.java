package africa.semicolon;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class TerminalReduceExample {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 20, 30, 40, 50, 60, 70, 80, 90, 100);
        Integer sum = numbers.stream()
                .reduce(0,(identity, element) -> identity + element);
        System.out.println(sum);


        Set<Integer> nums = Set.of(2, 3, 4);
        Integer product = nums.stream()
                .reduce(1,(identity, element) -> identity * element);
        System.out.println(product);
    }
}
