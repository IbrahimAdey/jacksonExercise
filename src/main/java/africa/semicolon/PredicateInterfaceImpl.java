package africa.semicolon;

import java.util.function.Predicate;

public class PredicateInterfaceImpl {
    public static void main(String[] args) {

        // A predicate is a functional interface that takes something as an argument and return a boolean value

        Predicate<String> predicate = (s) -> s.contains("Jane");
        System.out.println(predicate.test("Jane"));

        Predicate<Integer> isEven = (s) -> s % 2 == 0;
        System.out.println(isEven.test(4));
        System.out.println(isEven.and(isEven).test(5));
    }
}
