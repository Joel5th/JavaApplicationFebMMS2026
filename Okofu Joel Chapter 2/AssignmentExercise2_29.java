/*how to know int representation of a character 
and character is just one word, to write it u put the word in a single 'a'
You can determine a character’s integer equivalent by preceding that character with (int), 
as in (int) 'A' An operator of this form is called a cast operator*/ 

public class AssignmentExercise2_29{
	public static void main(String[] args){
		
		System.out.printf("The Character %c has the value %d%n",'A',((int) 'A'));
		System.out.printf("The Character %c has the value %d%n",'B',((int) 'B'));
		System.out.printf("The Character %c has the value %d%n",'C',((int) 'C')); 
		System.out.printf("The Character %c has the value %d%n",'a',((int) 'a')); 
		System.out.printf("The Character %c has the value %d%n",'b',((int) 'b')); 
		System.out.printf("The Character %c has the value %d%n",'c',((int) 'c'));
		System.out.printf("The Character %c has the value %d%n",'0',((int) '0')); 
		System.out.printf("The Character %c has the value %d%n",'1',((int) '1')); 
		System.out.printf("The Character %c has the value %d%n",'2',((int) '2')); 
		System.out.printf("The Character %c has the value %d%n",'$',((int) '$')); 
		System.out.printf("The Character %c has the value %d%n",'*',((int) '*')); 
		System.out.printf("The Character %c has the value %d%n",'+',((int) '+')); 
		System.out.printf("The Character %c has the value %d%n",'/',((int) '/')); 
	}
}

