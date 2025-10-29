package africa.semicolon;

import java.util.function.Function;

public class FunctionInterfaceImpl {
    public static void main(String[] args) {
        // a functional interface that takes something, and returns something else


        Function<String, Integer> function =
                (String name) -> name.length();
        System.out.println("Motun");
    }
}
