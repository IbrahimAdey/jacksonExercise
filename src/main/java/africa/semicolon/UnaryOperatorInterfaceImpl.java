package africa.semicolon;

import java.util.function.UnaryOperator;

public class UnaryOperatorInterfaceImpl {
    public static void main(String[] args) {

        // UnaryOperator is a functional interface that takes in something as an argument and return the same thing

        UnaryOperator<String> unaryOperator = (string) -> string.toUpperCase();
        System.out.println(unaryOperator.apply("hello"));

    }
}
