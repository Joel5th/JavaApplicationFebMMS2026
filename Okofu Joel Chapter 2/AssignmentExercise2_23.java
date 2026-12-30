import java.util.Scanner;


public class AssignmentExercise2_23{
	public static void main(String[] args){
		
		Scanner input = new Scanner(System.in); 
		
		System.out.print("Enter first num: ");
		int num1 = input.nextInt();
		
		System.out.print("Enter second num: "); 
		int num2 = input.nextInt();
		
		System.out.print("Enter third num: "); 
		int num3 = input.nextInt(); 
		
		System.out.print("Enter fourth num: "); 
		int num4 = input.nextInt(); 
		
		System.out.print("Enter fifth num: ");
		int num5 = input.nextInt(); 
		
		
		int largest = num1;
		if(num1 > num2)
			System.out.printf("%d is the largest number%n", num1);
		else if( num2 > num1)
			System.out.printf("%d is the largest number%n", num2); 
		if(num1 > num3)
			System.out.printf("%d is the largest number%n", num1); 
		else if(num3 > num1)
			System.out.printf("%d is the largest number%n", num3); 
		if(num1 > num4)
			System.out.printf("%d is the largest number%n", num1); 
		else if(num4 > num1)
			System.out.printf("%d is the largest number%n", num4); 
		if(num1 > num5)
			System.out.printf("%d is the largest number%n", num1); 
		else if(num5 > num1)
			System.out.printf("%d is the largest number%n", num5);



		int smallest = num1; 
		if(num1 < num2)
			System.out.printf("%d is the smallest number%n", num1); 
		else if(num2 > num1)
			System.out.printf("%d is the smallest number%n", num2); 
		if(num1 < num3)
			System.out.printf("%d is the smallest number%n", num1); 
		else if(num3 > num1)
			System.out.printf("%d is the smallest number%n", num3); 
		if(num1 < num4)
			System.out.printf("%d is the smallest number%n", num1); 
		else if(num4 > num1)
			System.out.printf("%d is the smallest number%n", num4); 
		if(num1 < num5)
			System.out.printf("%d is the smallest number%n", num1); 
		else if(num5 > num1)
			System.out.printf("%d is the smallest number%n", num5); 
			
	}
}