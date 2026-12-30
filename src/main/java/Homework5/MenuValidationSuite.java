package Homework5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class MenuValidationSuite {
    public static void main(String[] args) {
        ArrayList<String> expectedElements = new ArrayList<>();
        expectedElements.add("Dashboard");
        expectedElements.add("Users");
        expectedElements.add("Reports");
        expectedElements.add("Settings");

        ArrayList<String> actualElements = new ArrayList<>();
        actualElements.add("Settings");
        actualElements.add("Users");
        actualElements.add("dashboard");
        actualElements.add("Reports");
        actualElements.add("users");

        boolean duplicates = hasDuplicates(actualElements);
        if (duplicates){
            System.out.println("Duplicate check: Fail");
        }
        else {
            System.out.println("Duplicate check: Pass");
        }

        boolean matches = compareElements(expectedElements, actualElements);
        if (matches){
            System.out.println("Elements comparison: Pass");
        }
        else {
            System.out.println("Elements comparison: Fail");
        }


    }

    public static String normalize(String element) {
        return element.trim().toLowerCase();
    }

    public static boolean hasDuplicates(ArrayList<String> elements) {
        HashSet<String> uniqueElements = new HashSet<>();
        for (String element : elements) {
           String cleanedElement = normalize(element);

           if (!uniqueElements.add(cleanedElement)){
               return true;
           }
        }

        return false;
    }
    public static boolean compareElements(
            ArrayList<String> expectedElements,
            ArrayList<String> actualElements) {

        HashSet<String> expected = new HashSet<>();
        HashSet<String> actual = new HashSet<>();

        for (String element : expectedElements) {
            expected.add(normalize(element));
        }
        for (String element : actualElements) {
            actual.add(normalize(element));
        }

        return expected.equals(actual);

    }

}
