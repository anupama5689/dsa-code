import java.util.Arrays;
import java.util.Scanner;

public class AnagramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        if (isAnagram(str1, str2)) {
            System.out.println("✅ " + str1 + " and " + str2 + " are Anagrams.");
        } else {
            System.out.println("❌ " + str1 + " and " + str2 + " are NOT Anagrams.");
        }

        sc.close();
    }

    // Function to check anagram
    public static boolean isAnagram(String s1, String s2) {
        // Remove spaces & convert to lowercase for fair comparison
        s1 = s1.replaceAll("\\s", "").toLowerCase();
        s2 = s2.replaceAll("\\s", "").toLowerCase();

        // If lengths differ → not anagram
        if (s1.length() != s2.length()) {
            return false;
        }

        // Convert to char arrays & sort
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Compare sorted arrays
        return Arrays.equals(arr1, arr2);
    }
}
