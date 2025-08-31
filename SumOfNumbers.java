import java.util.Scanner;

class SumOfNumbers{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number for the Sum: ");		
		int num = sc.nextInt();
		
		sum(num);	
	}
	
	public static void sum(int num){
		int total = 0;
		for(int i = 1; i <= num; i++){
			total += i;
		}
		System.out.println("The sum of numbers from 1 to " + num + " is: " + total);
		
	}
}