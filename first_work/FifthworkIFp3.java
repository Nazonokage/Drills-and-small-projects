package first_work;

import java.util.Scanner;

public class FifthworkIFp3 {
	

	public static void main(String[] args) {	
		
		Scanner s = new Scanner (System.in);
		
		System.out.println("Hello");
		System.out.println("are you feeling well?");
		
		
		

		String answer = s.nextLine();
		
		if(answer.equalsIgnoreCase("yes"))
			
		{System.out.println("Hoo nice "+ "what a great day you have today");}
		
		else if	(answer.equalsIgnoreCase("no"))
		
		{System.out.println("ohh? what happend?");}
		
		else
			
		{System.out.println("invalid asnswer");}
	}

}
