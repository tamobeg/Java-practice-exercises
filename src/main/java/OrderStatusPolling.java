public class OrderStatusPolling {
    public static void main(String[] args) {
        String[] responses = {"PENDING", "PENDING", "PROCESSING", "COMPLETED", "COMPLETED"};

        int i = 0;
        int maxAttempts = 4;
        boolean isCompleted = false;
        while (i < maxAttempts && !isCompleted){
            System.out.println("Attempt " + (i + 1) + ": " + responses[i]);
            if (responses[i].equals("COMPLETED")){
                isCompleted = true;
            }
            i ++;
        }
        if (isCompleted){
            System.out.println("PASS: Order completed");
        }
        else {
            System.out.println("FAIL: Timeout reached");
        }
    }
}
