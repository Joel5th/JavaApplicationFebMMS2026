import java.util.Scanner; 

public class AssignmentExercise2_34{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter current world population: ");
        long population = input.nextLong();

        System.out.print("Enter annual growth rate (e.g. 1.1 for 1.1%): ");
        double growthRate = input.nextDouble() / 100;

        System.out.printf("Year 1: %.0f%n", population * (1 + growthRate));
        System.out.printf("Year 2: %.0f%n", population * Math.pow(1 + growthRate, 2));
        System.out.printf("Year 3: %.0f%n", population * Math.pow(1 + growthRate, 3));
        System.out.printf("Year 4: %.0f%n", population * Math.pow(1 + growthRate, 4));
        System.out.printf("Year 5: %.0f%n", population * Math.pow(1 + growthRate, 5));

		
	}
}