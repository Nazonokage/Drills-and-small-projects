package first_work;

import java.util.Scanner;

public class Sixthwork_SwitchStatement {

	public static void main(String[] args) {
		
		
		Scanner s = new Scanner (System.in);

		
		System.out.println("|| Enter Date ||");
		
		System.out.println("Enter month");
		int month =s.nextInt();

		
		
		
		
		String  monthW = null;
		
		switch (month) {
		case 1 :
			monthW = "Jan";
			break;
			case 2:
				monthW = "Feb";
				break;
			case 3:
				monthW = "Mar";
				break;
			case 4:
				monthW = "Apr";
				break;
			case 5:
				monthW = "May";
				break;
			case 6:
				monthW = "Jun";
				break;
			case 7:
				monthW = "Jul";
				break;
			case 8:
				monthW = "Aug";
				break;
			case 9:
				monthW = "Sep";
				break;
			case 10:
				monthW = "Oct";
				break;
			case 11:
				monthW = "Nov";
				break;
			case 12: 
				monthW = "Dec";
				break;
		
			default: 
			System.out.println("Invalid");
		}
			
		System.out.println("Enter Day");
		int day=s.nextInt();
	
		
		System.out.println("Enter Year");
		int yr= s.nextInt();

		if(day<30){
			System.out.print(monthW+" "+day+","+yr);
		}
		else{
			System.out.println("error number of day");
		}
			
		
		
}
	}


