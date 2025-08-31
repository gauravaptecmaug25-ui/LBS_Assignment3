import java.util.Scanner;

class PrintEvenNumbers{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number: ");		
		int num = sc.nextInt();
		
		EvenNumbers(num);
		
	}
	
	public static void EvenNumbers(int num){
		int n = 1;
		while(n <= num){
			if(n % 2 == 0){
				System.out.print(n + " ");
			}
			n++;
		}
	}
}