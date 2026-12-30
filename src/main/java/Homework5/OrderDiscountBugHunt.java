package Homework5;
public class OrderDiscountBugHunt {
    public static void main(String[] args) {
        double[] orderTotals = {120.0, 50.0, 200.0, 99.0};
        boolean isVip = false;

        int discountedCount = countDiscountedOrders(orderTotals, isVip);
        System.out.println("Orders eligible for discount: " + discountedCount);
        // Expected: 2 (only orders >= 100.0 for non-VIP)
    }

    public static int countDiscountedOrders(double[] totals, boolean isVip) {
        int count = 0;

        for (int i = 0; i < totals.length; i++) {
            double current = totals[i];

            if (isVip || current > 100.0) {
                count++;
            } else if (current == 50.0) {
                count++;
            }
        }
        return count;
    }
}

// პირობის მიხედვით, ფასდაკლება ეკუთვნის VIP მომხმარებელს ან 100 ლარის ან მეტის შენაძენს, ამიტომ 50 ლარის ცალკე შემოწმება იყო ზედმეტი
