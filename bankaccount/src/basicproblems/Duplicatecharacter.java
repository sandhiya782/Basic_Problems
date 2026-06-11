package basicproblems;
import java.util.Scanner;
public class Duplicatecharacter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.next();

        for(int i = 0; i < str.length(); i++) {

            int count = 0;

            for(int j = 0; j < str.length(); j++) {
                if(str.charAt(i) == str.charAt(j))
                    count++;
            }

            if(count > 1) {

                boolean a = false;

                for(int k = 0; k < i; k++) {
                    if(str.charAt(i) == str.charAt(k)) {
                        a = true;
                        break;
                    }
                }

                if(!a)
                    System.out.print(str.charAt(i) + " ");
            }
        }
    }
}
