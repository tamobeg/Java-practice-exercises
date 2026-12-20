import java.util.concurrent.CopyOnWriteArraySet;

public class ApiAndBugHandler {
    public static void main(String[] args) {

        int statusCode = 403; // Part A

        switch (statusCode) {
            case 200:
                System.out.println("PASS: OK");
                break;
            case 401:
            case 403:
                System.out.println("FAIL: Auth/Permission Error");
                break;
            case 404:
                System.out.println("FAIL: Not Found");
                break;
            case 500:
                System.out.println("FAIL: Server Error");
                break;
            default:
                System.out.println("WARNING: Unknown Status Code");
        }

        String severity = "high";  // Part B
        String newSeveruty = severity.toUpperCase();

        switch (newSeveruty) {
            case "CRITICAL":
            case "bLOCKER":
                System.out.println("Release Blocked!");
                break;
            case "HIGH":
                System.out.println("Fix in current sprint.");
                break;
            case "MEDIUM":
            case "LOW":
                System.out.println("Add to backlog.");
                break;
            default:
                System.out.println("Invalid severity.");
        }
    }
}
