package Homework5;

import java.util.ArrayList;
import java.util.HashMap;

public class CartCalculator {
    public static void main(String[] args) {
        HashMap<String, Double> productCatalog = new HashMap<>();
        productCatalog.put("laptop", 1200.0);
        productCatalog.put("mouse", 45.5);
        productCatalog.put("keyboard", 89.0);
        productCatalog.put("monitor", 350.0);

        ArrayList<String> items = new ArrayList<>();
        items.add("Laptop ");
        items.add("mouse");
        items.add("webcam");
        items.add("KEYBOARD");
        items.add("mouse");

        double total = 0;
        for (String order: items){

            String cleanedOrder = order.trim().toLowerCase();


            if (productCatalog.containsKey(cleanedOrder)){
                total += productCatalog.get(cleanedOrder);
            }
            else {
                System.out.println("პროდუქტი ვერ მოიძებნა: " + cleanedOrder);
            }
        }
        System.out.println("ჯამური თანხა: " + total);
    }
}
