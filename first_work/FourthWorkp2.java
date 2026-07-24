package first_work;

import java.util.Scanner;

public class FourthWorkp2 {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);

		int randomn []= new int [15];
		 randomn [0]= 9;
		 randomn [1]= 10;
		 randomn [2]= 11;
		 randomn [13]= 20;
		 randomn [14]= 24;
		 
		 System.out.println (randomn[13]+randomn [1]);
		
		String Emails[] = {"palagpat@gmail.com",
							"notsure@gmail.com",
							"virusinstaller@gmail.com",
							"yanimo@gmail.com"};
	
		String Usernames [] = {"Palagpat",
							"Notsure",
							"manuginstall",
							"Yanimo"};
	
		String Password []= {"palagpat123",
							"NDSurebol",
							"Virus123",
							"YTanimo123"};
	 
		int k = 0;
		
		System.out.println("index    :"+k);
		System.out.println("Emails   :"+Emails[k]);
		System.out.println("Username :"+Usernames[k]);
		System.out.println("Password :"+Password[k]);
		
		}

	}


