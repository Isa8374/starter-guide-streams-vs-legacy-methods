package guide;

import static guide.Shop.*;

import java.util.*;

public class LoopsWin {

    // Every step needs the budget that is left, so a loop fits better
    static List<Integer> budgetLoop() {
        List<Integer> shipped = new ArrayList<>();
        int budget = 500;
        for (Order o : ORDERS) {
            if (o.total() > budget) {
                break;
            }
            budget -= o.total();
            shipped.add(o.id());
        }
        return shipped;
    }

    public static void main(String[] args) {
        System.out.println("shipped = " + budgetLoop());
    }
}
