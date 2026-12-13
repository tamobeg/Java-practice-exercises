public class TestDataSetup {

    public static void main(String[] args) {
        String env = "testEnv";
        int clientID = 1111; // if the client's ID consists of 11 or more digits, we will need to use the 'long' data type
        String clientEmail = "test@test.com";
        double balance = 100;
        boolean verificationStatus = true;
        System.out.println(env);
        System.out.println(clientID);
        System.out.println(clientEmail);
        System.out.println(balance);
        System.out.println(verificationStatus);

    }
}
