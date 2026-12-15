public class LoginValidationTest {
    public static void main(String[] args) {
        String expectedMessage = "Welcome, Admin!";
        String actualUiMessage = "  welcome, admin!  ";
        boolean isAccountActive = true;
        int failedAttempts = 2;

        actualUiMessage = actualUiMessage.trim();

        if (expectedMessage.equalsIgnoreCase(actualUiMessage)
                && isAccountActive == true
                && failedAttempts <3) {
            System.out.println("PASS: Login validation succeeded.");
        }
        else {
            System.out.println("FAIL: Login validation failed.");
        }
    }
}
