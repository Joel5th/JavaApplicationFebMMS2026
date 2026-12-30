import java.util.Scanner;


public class AssignmentExercise2_30{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in); 
	
	System.out.print("Enter a five-digit number:");
	int num = input.nextInt();
	
	int digit5 = num % 10;
	num = num / 10; 
	
	int digit4 = num % 10;
	num = num / 10; 
	
	int digit3 = num % 10;
	num = num / 10;
	
	int digit2 = num % 10;
	num = num / 10;
	
	int digit1 = num % 10;
	num = num / 10;
	
	System.out.printf("%d %d %d %d %d%n", digit1,digit2,digit3,digit4,digit5);
	
	input.close();
	
	}
}