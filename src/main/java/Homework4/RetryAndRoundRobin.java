package Homework4;

import java.util.ArrayList;

public class RetryAndRoundRobin {
    public static void main(String[] args) {
        String[] responses = {"503_ERROR", "TIMEOUT", "200_OK", "200_OK"}; // part A

        int maxAttempts = 3;
        int attempt = 0;
        boolean isSuccess = false;
        int index = 0;

        do {
            attempt++;

            String response = responses[index];

            System.out.println("Attempt: " + attempt);
            System.out.println("Response: " + response);

            index++;

            if (response.equals("200_OK")) {
                isSuccess = true;
                break;
            }

        } while (attempt < maxAttempts && attempt < responses.length);

        if (isSuccess){
            System.out.println("PASS");
        }
        else {
            System.out.println("FAIL");
        }
        System.out.println("---------------------------------------------------------");

        ArrayList<String> testAccounts = new ArrayList<>();
        testAccounts.add("qa_1@test.com");
        testAccounts.add("qa_2@test.com");
        testAccounts.add("qa_3@test.com");

       int totalTests = 7;

        for (int i = 0; i < totalTests; i++) {
            if (!testAccounts.isEmpty()){
                int index2 =  i % testAccounts.size();
                System.out.println("Test: " + (i + 1) + ": " + testAccounts.get(index2));
            }


        }








    }
}
