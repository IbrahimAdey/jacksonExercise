package africa.semicolon;

import java.util.Optional;
import java.util.Random;
import java.util.function.Supplier;

public class SupplierInterfaceImpl {
    public static void main(String[] args) {
        // A Supplier is a functional interface that
        // takes nothing and returns something

        Supplier<Integer> supplier = () ->
                new Random().nextInt(0, 9);
        System.out.println(supplier.get());

        Integer number = Optional.of(4).orElseThrow(()->new RuntimeException
                ("Number is not present"));

        System.out.println(number);



            }
        }
