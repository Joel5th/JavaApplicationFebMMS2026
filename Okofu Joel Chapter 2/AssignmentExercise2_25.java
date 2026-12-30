import java.util.Scanner; 

public class AssignmentExercise2_25{
	public static void main(String[] args){
		Scanner input  = new Scanner(System.in);
		
		System.out.print("Enter a number"); 
		int num = input.nextInt();
		
		if(num % 2 == 0)
			System.out.printf("Right %d is obviously an even number", num); 
		
		else
			System.out.printf("Damn %d is an odd number", num); 
		
		input.close(); 
		
	
	}
} 


