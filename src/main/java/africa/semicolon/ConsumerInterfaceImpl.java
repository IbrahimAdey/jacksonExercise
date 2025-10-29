package africa.semicolon;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerInterfaceImpl {
    public static void main(String[] args) {
            //  A Consumer is a functional interface that takes something as an
            //        argument and return nothing
        Consumer<String> consumer = (word)-> {
            System.out.println("You entered: " + word);
        };
//        consumer.accept("Hello");

            List<String> words = Arrays.asList("Hello", "World");

            words.forEach((word)-> System.out.println("You entered: " + word));
        }
    }
