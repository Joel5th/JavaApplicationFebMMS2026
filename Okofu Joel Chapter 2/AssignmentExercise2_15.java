import java.util.Scanner; 

public class AssignmentExercise2_15{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in); 
		
		System.out.print("Enter first number");
		int num1 = input.nextInt(); 
		
		System.out.print("Enter Second number");
		int num2 = input.nextInt();
		
		input.close();
		
		System.out.printf("Sum is %d%n", num1 + num2);
		System.out.printf("Product is %d%n", num1 * num2);
		System.out.printf("Difference is %d%n", num1 - num2);
		System.out.printf("Quotient is %d%n", num1 / num2); 
		
		
		
	}
}