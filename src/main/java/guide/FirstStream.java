package guide;

import static guide.Shop.*;

import java.util.*;

public class FirstStream {

    // Java 7: filter, sort and collect the names step by step
    static List<String> java7() {
        List<Order> paid = new ArrayList<>();
        for (Order o : ORDERS) {
            if (o.paid() && o.total() >= 50) {
                paid.add(o);
            }
        }
        Collections.sort(paid, new Comparator<Order>() {
            @Override
            public int compare(Order a, Order b) {
                return Integer.compare(b.total(), a.total());
            }
        });
        List<String> names = new ArrayList<>();
        for (Order o : paid) {
            names.add(o.customer());
        }
        return names;
    }

    // Stream: the same steps, one per line
    static List<String> stream() {
        List<String> names = ORDERS.stream()
            .filter(o -> o.paid() && o.total() >= 50)
            .sorted(Comparator.comparingInt(Order::total).reversed())
            .map(Order::customer)
            .toList();
        return names;
    }

    public static void main(String[] args) {
        same("names", java7(), stream());
    }
}
