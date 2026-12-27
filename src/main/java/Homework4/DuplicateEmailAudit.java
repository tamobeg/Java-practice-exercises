package Homework4;

import java.util.ArrayList;
import java.util.HashSet;

public class DuplicateEmailAudit {
    public static void main(String[] args) {
        ArrayList<String> scrapedEmails = new ArrayList<>();
        scrapedEmails.add("ana@test.com");
        scrapedEmails.add("giorgi@test.com");
        scrapedEmails.add("nino@test.com");
        scrapedEmails.add("Giorgi@test.com");
        scrapedEmails.add("ana@test.com");
        scrapedEmails.add("luka@test.com");

        HashSet<String> uniqueEmails = new HashSet<>();
        ArrayList<String> duplicates = new ArrayList<>();
        for (String Emails : scrapedEmails){
           Emails =  Emails.trim();
            if (Emails.isEmpty()){
                continue;
            }
            Emails = Emails.toLowerCase();
            if (!uniqueEmails.add(Emails)){
                duplicates.add(Emails);

            }
        }
        System.out.println(duplicates);
        System.out.println("uniqueEmails: " + uniqueEmails.size());
        if (duplicates.isEmpty()){
            System.out.println("PASS: No duplicate emails found.");
        }
        else {
            System.out.println("FAIL: Duplicate emails detected.");
        }


    }
}
