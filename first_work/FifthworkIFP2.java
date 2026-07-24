package first_work;

import java.util.Scanner;

public class FifthworkIFP2 {

	public static void main(String[] args) {
		
		Scanner s = new Scanner (System.in);
		System.out.println("Hit the target");
		System.out.println("score the damage you dealt");

		int dmg = s.nextInt();
	
		if(dmg >=100 ) {System.out.println("Fatal strike");
		}else if (dmg >=50){System.out.println("critical strike");
		}else if (dmg >=25){System.out.println("Decent hit");
		}else {System.out.println("Missed");}

	}

}
