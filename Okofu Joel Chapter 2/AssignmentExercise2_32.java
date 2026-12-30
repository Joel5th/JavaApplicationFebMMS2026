import java.util.Scanner;
 
public class AssignmentExercise2_32{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter first number:"); 
		int num1 = input.nextInt();
		if(num1 > 1)
			System.out.printf("%d is a Positive number%n", num1); 
		else if(num1 < 0)
			System.out.printf("%d is a Negativer number%n", num1); 
		else if(num1 == 0)
			System.out.printf("Number is %d%n", num1);
		
		
		System.out.print("Enter second number:");
		int num2 = input.nextInt();
		if(num2 > 1)
			System.out.printf("%d is a Positive number%n", num2); 
		else if(num2 < 0)
			System.out.printf("%d is a Negativer number%n", num2); 
		else if(num2 == 0)
			System.out.printf("Number is %d%n", num2);
			
		
		System.out.print("Enter third number:");
		int num3 = input.nextInt();
		if(num3 > 1)
			System.out.printf("%d is a Positive number%n", num3); 
		else if(num3 < 0)
			System.out.printf("%d is a Negativer number%n", num3); 
		else if(num3 == 0)
			System.out.printf("Number is %d%n", num3);
		
		System.out.print("Enter fourth number:");
		int num4 = input.nextInt();
		if(num4 > 1)
			System.out.printf("%d is a Positive number%n", num4); 
		else if(num4 < 0)
			System.out.printf("%d is a Negativer number%n", num4); 
		else if(num4 == 0)
			System.out.printf("Number is %d%n", num4);
		
		System.out.print("Enter fifth number:");
		int num5 = input.nextInt();
		if(num5 > 1)
			System.out.printf("%d is a Positive number%n", num5); 
		else if(num5 < 0)
			System.out.printf("%d is a Negativer number%n", num5); 
		else if(num5 == 0)
			System.out.printf("Number is %d%n", num5); 
		input.close(); 
	}
}