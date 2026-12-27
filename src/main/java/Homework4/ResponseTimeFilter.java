package Homework4;

import java.util.ArrayList;

public class ResponseTimeFilter {
    public static void main(String[] args) {
        ArrayList<Integer> responseTimes = new ArrayList<>();
        responseTimes.add(120);
        responseTimes.add(-1);
        responseTimes.add(450);
        responseTimes.add(0);
        responseTimes.add(890);
        responseTimes.add(300);
        responseTimes.add(1500);
        responseTimes.add(210);

        ArrayList<Integer> validTimes = new ArrayList<>();
        ArrayList<Integer> slowTimes = new ArrayList<>();

        for (Integer times : responseTimes){
            if (times <= 0){
                continue;
            }
            validTimes.add(times);

            if (times > 500){
                slowTimes.add(times);
            }
        }
        System.out.println("Valid count: " + validTimes.size());
        System.out.println(slowTimes);



    }
}
