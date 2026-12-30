import java.util.Scanner;

public class AssignmentExercise2_16{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter first number");
		int num1 = input.nextInt();
		
		System.out.print("Enter second number"); 
		int num2 = input.nextInt();
		
		input.close(); 
		
		if(num1 > num2)
			System.out.printf("%d is larger%n", num1);
		else if(num2 > num1)
			System.out.printf("%d is larger%n", num2);
		else
			System.out.printf("These numbers are equal"); 
	
	}
}