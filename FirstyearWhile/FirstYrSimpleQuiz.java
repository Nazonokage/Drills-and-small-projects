package FirstyearWhile;

import java.util.Scanner;

public class FirstYrSimpleQuiz {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner MyObj = new Scanner(System.in);
		
		int lives = 2;
		String ans;
		
		while(lives>0) {
			System.out.println("Ano ang Pambansang hayop ng Pilipinas");
			System.out.print("Sagot :");
			ans = MyObj.nextLine();
			
			if(ans.equalsIgnoreCase("Kalabaw"))break;
			else if(ans.equalsIgnoreCase("Carabao"))break;
			else lives--;
			System.out.print("");
			
			
			
		}
		if(lives > 0) System.out.println("Nice");
		else System.out.println("hala minus");	}

}
