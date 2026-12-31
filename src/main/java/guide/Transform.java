package guide;

import static guide.Shop.*;

import java.util.*;
import java.util.stream.*;

public class Transform {

    // All items, sorted and without duplicates
    static Set<String> itemsLegacy() {
        Set<String> items = new TreeSet<>();
        for (Order o : ORDERS) {
            for (String item : o.items()) {
                items.add(item);
            }
        }
        return items;
    }

    static List<String> itemsStream() {
        List<String> items = ORDERS.stream()
            .flatMap(o -> o.items().stream())
            .distinct()
            .sorted()
            .toList();
        return items;
    }

    // Total of all paid orders
    static int sumLegacy() {
        int revenue = 0;
        for (Order o : ORDERS) {
            if (o.paid()) {
                revenue += o.total();
            }
        }
        return revenue;
    }

    static int sumStream() {
        int revenue = ORDERS.stream()
            .filter(Order::paid)
            .mapToInt(Order::total)
            .sum();
        return revenue;
    }

    // Is there an unpaid order?
    static boolean anyLegacy() {
        boolean unpaid = false;
        for (Order o : ORDERS) {
            if (!o.paid()) {
                unpaid = true;
                break;
            }
        }
        return unpaid;
    }

    static boolean anyStream() {
        boolean unpaid = ORDERS.stream()
            .anyMatch(o -> !o.paid());
        return unpaid;
    }

    public static void main(String[] args) {
        same("items", new ArrayList<>(itemsLegacy()), itemsStream());
        same("revenue", sumLegacy(), sumStream());
        same("unpaid", anyLegacy(), anyStream());
    }
}
