import java.util.Scanner;

class DisplayPositiveNumbers{
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String args[]){
		isPositive();
	}
	
	public static void isPositive(){
		int num;
		do{
			System.out.println("Enter the postive Number: ");
			num = sc.nextInt();
		}while(num<=0);
		System.out.println("Your entered positive number is: " + num);
	}
}