package africa.semicolon;

import java.util.Map;
import java.util.function.BiConsumer;

public class BiConsumerInterfaceImpl {
    public static void main(String[] args) {

            //  A BiConsumer is a functional interface that takes two things
            //  as an argument and return nothing

        BiConsumer<String, Long> biConsumer =(word, count)->{
            String text = "My name is %s and I am %d years old";
            System.out.println(String.format(text, word, count));
        };

        biConsumer.accept("Motun", 45L);

        Map<String, Long> map = Map.of(
                "John", 45L,
                "Femi", 25L,
                "Jane", 30L
        );

        map.forEach(biConsumer);

        }
    }
