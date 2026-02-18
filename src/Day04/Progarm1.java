package Day04;
import java.util.Scanner;
public class Progarm1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the day");
		String day = sc.nextLine();
		// TODO Auto-generated method stub
		switch(day) {
		case "Monday" :  System.out.println("monday");
                         break;
        case "Tuesday" :  System.out.println("tuesday");
                         break;
		case "Wednesday" :  System.out.println("wednesday");
                         break;
		case "Thursday" :  System.out.println("thursday");
                           break;
		case "Friday" :  System.out.println("friday");
                          break;
		case "Saturday" :  System.out.println("saturday");
                            break;
	 	case "Sunday" :  System.out.println("sunday");
                         break;
        default: System.out.println("invalid day");
                    
		}
		sc.close();

	}

}
