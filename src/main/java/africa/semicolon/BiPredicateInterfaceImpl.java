package africa.semicolon;

import java.util.function.BiPredicate;

public class BiPredicateInterfaceImpl {
    public static void main(String[] args) {

        // A BiPredicate is a functional interface that takes 2 things as an argument and returns Boolean Value

        BiPredicate<String, String> biPredicate = (s1, s2) ->
                s1.length() == s2.length();
        System.out.println(biPredicate.test("Motun", "De"));
        System.out.println(biPredicate.test("Motun", "Rayo"));
    }
}
