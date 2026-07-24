package first_work;

import java.util.Scanner;

public class FifthworkIFp4 {

	public static void main(String[] args) {
		
		Scanner s = new Scanner (System.in);
		System.out.println("Enter your grade");

		float grade = s.nextInt();
		boolean num = false	;
		
		if(grade >=100 ) 
		{System.out.println("Impossible!!!");
		
		}else if (grade>=98){System.out.println("With highest honors");
		
		}else if (grade >=95){System.out.println("with high honors");
		
		}else if (grade >=90){System.out.println("with honors");
		
		}else if (grade >=75){System.out.println("Passed");
		
		}else{System.out.println("Fail");


	}

}}
