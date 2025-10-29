package africa.semicolon;

import java.util.function.BiFunction;

public class BiFunctionInterfaceImpl {
    public static void main(String[] args) {

        // A Bifunction is a Functional interface that takes 2 things and returns something else

        BiFunction<String, String, Integer> biFunction = (word1, word2) ->
                word1.length() + word2.length();
        System.out.println(biFunction.apply("Motun", "De"));


        }
    }
