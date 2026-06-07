package task1;

public class Employee {
	int empId;
	String empName;
	double[] monthlySalary=new double[3];
	
	Employee(int empId,String empName,double[] monthlySalary) {
		this.empId=empId;
		this.empName=empName;
		this.monthlySalary=monthlySalary;
	}
	double CalculateTotalSalary() {
		double total=0;
		for(double salary:monthlySalary) {
			total+=salary;
			
		}
		return total;
	}
	
	double CalculateAverageSalary() {
		return CalculateTotalSalary()/monthlySalary.length;
	}
	
	int countVowels() {
		int count=0;
		String name=empName.toLowerCase();
		for(int i=0;i<name.length();i++) {
			char ch=name.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				count++;
			}
		}
		return count;
	}
	String reverseName() {
		String rev="";
		for(int i=empName.length()-1;i>=0;i--) {
			rev+=empName.charAt(i);
		}
		return rev;
	}
	
	void displayDetails() {
		System.out.println("\nEmployee ID:" +empId);
		System.out.println("Employee Name:" +empName);
		System.out.println("\nTotal Salary:"+(int) CalculateTotalSalary());
		System.out.println("Average Salary:"+(int) CalculateAverageSalary());
		System.out.println("\nNumber of Vowels:"+countVowels());
		System.out.println("\nReversed Name:"+reverseName());
		
	}
	

}
