package files;

import java.io.File;
import java.io.IOException;

public class NewFile {

	public static void main(String[] args) {
		File f=new File("C:\\Users\\H P\\Desktop\\bankaccount\\src\\student.txt");
		try {
	if(f.createNewFile()) {
		System.out.println("File Created Successfully");
	}
	else {
		System.out.println("problem in creating file");
	}
		}
		catch(IOException e) {
			System.out.println("error occured");
			e.printStackTrace();
			
		}

	}

}

