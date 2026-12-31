package guide;

import static guide.Shop.*;

import java.util.*;
import java.util.stream.*;

public class Pitfalls {

    static void expect(Class<? extends Exception> type, Runnable code) {
        try {
            code.run();
        } catch (Exception e) {
            if (type.isInstance(e)) {
                System.out.println("as expected: " + e);
                return;
            }
            throw e;
        }
        throw new AssertionError("no " + type.getSimpleName());
    }

    public static void main(String[] args) {
        // A stream can only be used once
        expect(IllegalStateException.class, () -> {
            Stream<Order> paid = ORDERS.stream().filter(Order::paid);
            long count = paid.count();
            List<Order> list = paid.toList();   // IllegalStateException
        });

        // Not good: changes a list outside of the stream
        List<String> bad = new ArrayList<>();
        ORDERS.stream()
            .filter(Order::paid)
            .forEach(o -> bad.add(o.customer()));

        // Better: the stream creates the list
        List<String> right = ORDERS.stream()
            .filter(Order::paid)
            .map(Order::customer)
            .toList();
        same("side effect", bad, right);

        // The list from toList() cannot be changed
        expect(UnsupportedOperationException.class, () -> {
            List<String> names = ORDERS.stream().map(Order::customer).toList();
            names.add("Fritz");   // UnsupportedOperationException
        });
    }
}
