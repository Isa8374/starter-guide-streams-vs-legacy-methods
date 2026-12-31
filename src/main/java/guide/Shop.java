package guide;

import java.util.List;

public class Shop {

    // Sample data for all examples
    record Order(int id, String customer, String city,
                 int total, boolean paid, List<String> items) {}

    static final List<Order> ORDERS = List.of(
        new Order(1, "Anna",  "Vienna", 120, true,  List.of("keyboard", "mouse")),
        new Order(2, "Ben",   "Graz",    40, true,  List.of("mouse")),
        new Order(3, "Clara", "Vienna", 310, true,  List.of("monitor")),
        new Order(4, "David", "Linz",    75, false, List.of("headset")),
        new Order(5, "Anna",  "Vienna",  60, true,  List.of("headset")),
        new Order(6, "Eva",   "Graz",   220, false, List.of("monitor", "cable")));

    // Prints the result, fails if both versions are different
    static void same(String name, Object legacy, Object stream) {
        if (!legacy.equals(stream)) {
            throw new AssertionError(name + ": " + legacy + " != " + stream);
        }
        System.out.println(name + " = " + stream);
    }
}
