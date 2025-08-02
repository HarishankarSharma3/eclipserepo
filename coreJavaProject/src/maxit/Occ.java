package maxit;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Occ {
    public static void main(String[] args) {
        /*String s = "aaabbbcccdd";*/
    	Scanner sc = new Scanner(System.in);
System.out.println("Enter the occurance");
String s = sc.nextLine();
        Map<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1); // Fix: Start count from 0, not 1
        }

        // Print the result to verify the character occurrences
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

