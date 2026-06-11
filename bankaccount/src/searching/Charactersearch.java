package searching;
import java.util.Scanner;
public class Charactersearch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s= sc.nextLine();
		char ch='v';
		boolean a = false;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==ch) {
				a=true;
				System.out.println("Character found: "+i);
				
			}
		}
		if(a == false)
		System.out.println("Character not found");
	}





	
	}
	



