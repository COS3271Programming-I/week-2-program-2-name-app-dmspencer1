// Dalila Spencer
// 2026-01-29

package dms_week2;

import java.util.Scanner;
public class Program1 {
	static Scanner userinput = new Scanner(System.in);
	public static void main(String[] args) {
		

		String first; 
		String middle;
		String last;
		
		System.out.print("Enter your first name: ");
		first = userinput.nextLine();
		System.out.print("Enter your middle name or initial: ");
		middle = userinput.nextLine();
		System.out.print("Enter your last name: ");
		last = userinput.nextLine();
		
		System.out.print("You got this " + first + " " + middle + " " + last + "! " + "\uD83D\uDE01\uD83D\uDC4D");
		
	}

}
