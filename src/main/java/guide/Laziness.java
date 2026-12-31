package guide;

import static guide.Shop.*;

import java.util.*;

public class Laziness {

    // peek prints every order that the stream really looks at
    public static void main(String[] args) {
        Optional<String> first = ORDERS.stream()
            .peek(o -> System.out.println("look at order " + o.id()))
            .filter(o -> o.total() > 200)
            .map(Order::customer)
            .findFirst();
        System.out.println(first.orElse("nobody"));
    }
}
