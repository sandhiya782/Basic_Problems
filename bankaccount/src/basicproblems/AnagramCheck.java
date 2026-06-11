package basicproblems;
import java.util.Scanner;

public class AnagramCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s1 = sc.next();
        String s2 = sc.next();

        if(s1.length() != s2.length()) {
            System.out.println("False");
            return;
        }

        boolean isAnagram = true;

        for(int i = 0; i < s1.length(); i++) {

            char ch = s1.charAt(i);

            int count1 = 0;
            int count2 = 0;

            for(int j = 0; j < s1.length(); j++) {
                if(s1.charAt(j) == ch)
                    count1++;
            }

            for(int j = 0; j < s2.length(); j++) {
                if(s2.charAt(j) == ch)
                    count2++;
            }

            if(count1 != count2) {
                isAnagram = false;
                break;
            }
        }

        System.out.println(isAnagram);
    }
}
