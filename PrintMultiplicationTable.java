import java.util.Scanner;

class PrintMultiplicationTable{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number for the Table: ");		
		int num = sc.nextInt();
		
		multiplicationTable(num);	
	}
	
	public static void multiplicationTable(int num){
		
		for(int i = 1; i <= 10; i++){
			System.out.println(num + " X " + i + " = " + num*i);
		}   
	}
}