public class StatusCodeAudit {
    public static void main(String[] args) {
        int[] statusCodes = {200, 200, 404, 200, 500, 401, 200, 500};
        int passed = 0;
        int failed = 0;
        for (int i = 0; i < statusCodes.length; i++) {
            if (statusCodes[i] == 200) {
                passed++;
            }
            if (statusCodes[i] != 200) {
                failed++;
                System.out.println("FAIL at index [" + i + "] -> Code: " + statusCodes[i]);
            }

        }
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed > 0){
            System.out.println("Overall Status: TEST SUITE FAILED");
        }
        else {
            System.out.println("Overall Status: TEST SUITE PASSED");
        }
    }
}
