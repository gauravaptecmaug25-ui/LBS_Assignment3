import java.util.Scanner;

class AgeChecker{
	
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your age: ");		
		int age = sc.nextInt();
		
		ageCategory(age);
	}
	
	public static void ageCategory(int age){
		if(age < 18){
			System.out.println("You're a Kid!");
		}else if(age >= 18 || age < 60){
			System.out.println("You're an Adult!");		
		}else{
			System.out.println("You're a Senior Citizen!");		
		}
	}
}