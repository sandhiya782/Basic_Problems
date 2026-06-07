package task1;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int empId=sc.nextInt();
		sc.nextLine();
		String empName=sc.nextLine();
		double[] salaries=new double[3];
		for(int i=0;i<3;i++) {
			salaries[i]=sc.nextDouble();
		}
		Employee emp=new Employee(empId,empName,salaries);
		emp.displayDetails();
		sc.close();
	}

}
