package guide;

import static guide.Shop.*;

import java.util.*;
import java.util.stream.*;

public class Refactoring {

    // Before: add up, sort and join by hand
    static String topCustomersLegacy(List<Order> orders, int limit) {
        Map<String, Integer> spent = new HashMap<>();
        for (Order o : orders) {
            if (o.paid()) {
                Integer old = spent.get(o.customer());
                spent.put(o.customer(), old == null ? o.total() : old + o.total());
            }
        }
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(spent.entrySet());
        Collections.sort(entries, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> a,
                               Map.Entry<String, Integer> b) {
                return b.getValue().compareTo(a.getValue());
            }
        });
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < entries.size() && i < limit; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(entries.get(i).getKey());
        }
        return sb.toString();
    }

    // After: one stream and a small helper method
    static String topCustomers(List<Order> orders, int limit) {
        return spentPerCustomer(orders).entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .limit(limit)
            .map(Map.Entry::getKey)
            .collect(Collectors.joining(", "));
    }

    static Map<String, Integer> spentPerCustomer(List<Order> orders) {
        return orders.stream()
            .filter(Order::paid)
            .collect(Collectors.groupingBy(Order::customer, Collectors.summingInt(Order::total)));
    }

    public static void main(String[] args) {
        for (int limit = 0; limit <= 5; limit++) {
            same("top " + limit, topCustomersLegacy(ORDERS, limit),
                                 topCustomers(ORDERS, limit));
        }
        same("empty", topCustomersLegacy(List.of(), 3), topCustomers(List.of(), 3));
    }
}
