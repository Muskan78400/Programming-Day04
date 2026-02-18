package Day04;

public class Calculator {
	public static int add(int a,int b) {
		return a+b;
	}
	public static int sub(int a,int b) {
		return a-b;
	}
	public static int mul(int a,int b) {
		return a*b;
	}
	public static int div(int a,int b) {
		return a/b;
	}
	public static int modulus(int a,int b) {
		return a%b;
	}
   

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		char c = '+';
		int n1 = 10;
		int n2 = 20;
		
		int res =0;
		switch(c) {
		case '+': 
			res = add(n1,n1);
			break;
		case '-': 
			res = sub(n1,n1);
			break;
		case '*': 
			res = mul(n1,n1);
			break;
		case '/': 
			res = div(n1,n1);
			break;
		case '%': 
			res = modulus(n1,n1);
			break;
	  default:  System.out.println("invalid operation");
			
		}
		System.out.println("Result: " + res);
		

	}

}
