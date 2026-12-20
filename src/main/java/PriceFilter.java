import java.util.Arrays;

public class PriceFilter {
    public static void main(String[] args) {
        double[] prices = {15.5, 120.0, 45.0, 210.5, 89.9, 10.0};

       double sum = 0;
       int count = 0;
       for (int i = 0; i < prices.length; i++) {

           if (prices[i] > 50) {
               System.out.println(prices[i]);

               sum = sum + prices[i];
               count++;
           }
       }
            count ++;
            System.out.println("რაოდენობა: " + sum);
            System.out.println("ჯამი: " + count);
    }
}
