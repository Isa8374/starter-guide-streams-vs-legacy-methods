package guide;

import static guide.Shop.*;

import java.util.*;
import java.util.stream.*;

public class Grouping {

    // Java 7: create the list for each new city by hand
    static Map<String, List<Order>> java7() {
        Map<String, List<Order>> byCity = new TreeMap<>();
        for (Order o : ORDERS) {
            List<Order> list = byCity.get(o.city());
            if (list == null) {
                list = new ArrayList<>();
                byCity.put(o.city(), list);
            }
            list.add(o);
        }
        return byCity;
    }

    // computeIfAbsent creates a missing list for us
    static Map<String, List<Order>> java8Loop() {
        Map<String, List<Order>> byCity = new TreeMap<>();
        for (Order o : ORDERS) {
            byCity.computeIfAbsent(o.city(), c -> new ArrayList<>()).add(o);
        }
        return byCity;
    }

    // groupingBy does everything in one step
    static Map<String, List<Order>> stream() {
        Map<String, List<Order>> byCity = ORDERS.stream()
            .collect(Collectors.groupingBy(Order::city));
        return byCity;
    }

    static Map<String, Integer> revenueLegacy() {
        Map<String, Integer> revenue = new TreeMap<>();
        for (Order o : ORDERS) {
            revenue.merge(o.city(), o.total(), Integer::sum);
        }
        return revenue;
    }

    // summingInt adds up the totals of each city
    static Map<String, Integer> revenueStream() {
        Map<String, Integer> revenue = ORDERS.stream()
            .collect(Collectors.groupingBy(
                Order::city,
                TreeMap::new,
                Collectors.summingInt(Order::total)));
        return revenue;
    }

    public static void main(String[] args) {
        same("java 7 / java 8 loop", java7(), java8Loop());
        same("byCity", java7(), stream());
        same("revenue", revenueLegacy(), revenueStream());
    }
}
