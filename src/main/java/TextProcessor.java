public class TextProcessor {
    public static void main(String[] args) {
        String rawText = "   Java Automation Course 2026   ";
        String changedText = rawText.trim().toLowerCase().replace("2026", "2027");

        if (changedText.contains("automation")){
            System.out.println(changedText);
        }
        else {
            System.out.println("ar sheicavs");
        }
    }
}
