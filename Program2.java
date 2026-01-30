// Dalila Spencer
// 2026-01-29

package dms_week2;

import java.util.Scanner;
public class Program2 {
	static Scanner userinput = new Scanner(System.in);
	public static void main(String[] args) {
		

		String first; 
		String middle;
		String last;
		double sleep;
		
		
		System.out.print("Enter your first name: ");
		first = userinput.nextLine();
		System.out.print("Enter your middle name or initial: ");
		middle = userinput.nextLine();
		System.out.print("Enter your last name: ");
		last = userinput.nextLine();
		System.out.print("How many hours of sleep do you get in a day on average?: ");
		sleep = userinput.nextDouble();
		
		System.out.print("Name: " + first + " " + middle + " " + last);
		System.out.format("\nAverage sleep in hours: %.1f", sleep);
		
	}

}
