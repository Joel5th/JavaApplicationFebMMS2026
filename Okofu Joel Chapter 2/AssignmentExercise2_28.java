import java.util.Scanner; 

public class AssignmentExercise2_28{
	public static void main(String[] args){
		
		Scanner input = new Scanner(System.in); 
		
		
		System.out.print("Enter radius:");
		int radius = input.nextInt();
		
		
		System.out.printf("Diameter is %d%n", 2*radius);
		// Math.pi is to get Pi 
		System.out.printf("Circumference is %f%n",2 * Math.PI * radius);
		System.out.printf("Area is %f%n",Math.PI * radius*radius);
	}
} 
