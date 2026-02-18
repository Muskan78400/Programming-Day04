package Day04;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int digit;
int num = 87236;
int rev = 0;
int n1 = num;
while(num > 0) {
	digit = num % 10;
	rev = rev * 10 + digit;
	num = num / 10;
}
System.out.println("reverse" +rev);
if(n1 == rev) {
	System.out.println("palindrome");
}
else {
	System.out.println("not a palindrome");
}
	}

}
