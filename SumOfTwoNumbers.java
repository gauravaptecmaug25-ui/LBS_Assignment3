import java.util.Scanner;

class SumOfTwoNumbers{
	
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Number: ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter Second Number: ");
		int num2 = sc.nextInt();
		
		System.out.println("Addition of numbers is: " + add(num1, num2));
	}
	
	public static int add(int a, int b){
		return a+b;
	}
}