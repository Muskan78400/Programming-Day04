package Day04;
import java.util.Scanner;


public class NestedSwitch {

    public static void main(String[] args) {
    	int balance = 15000;
    	int money =0;
    	
    	
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the ATM  ");
        System.out.println("Select 1 for Savings");
        System.out.println("select 2 for Current");
        int c = sc.nextInt();


        switch (c) {
            case 1:
                System.out.println("You selected Savings Account");
               
                int d = sc.nextInt();
                switch (d) {
                    case 1: System.out.println("now enter the amount");
                    	money = sc.nextInt();
                        System.out.println("You selected Deposit" +money);
                        balance += money;
                        break;
                    case 2: money = sc.nextInt();
                        System.out.println("You selected Withdraw" +money);
                        balance = balance - money;
                        break;
                    case 3:
                        System.out.println("You selected checkBalance" +balance);
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
                break;
            case 2:
                System.out.println("You selected Current Account");
                int e = sc.nextInt();
                switch (e) {
                    case 1:
                        System.out.println("You selected Deposit");
                        break;
                    case 2:
                    	
                        System.out.println("You selected Withdraw");
                        break;
                    case 3:
                        System.out.println("You selected checkBalance");
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
                break;
        
            default:
                break;
        }
        sc.close();

    }

}
