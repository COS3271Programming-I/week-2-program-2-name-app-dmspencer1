// Dalila Spencer
// 2026-01-29

package dms_week2;

public class Program3 {
	public static void main(String[] args) {
		
		int num;
		
		num = ((int) (Math.random()*256)); 
		
		String binary = Integer.toBinaryString(num);  //character converted to binary
		String hex = Integer.toHexString(num);
		
		System.out.format("The random number is                 : " + num);
		System.out.format("\nThis number in binary is             : " + binary);
		System.out.format("\nThis number in hexadecimal is        : " + hex);
		System.out.format("\nThe corresponding ASCII character is : \"" + (char)num + "\"");
		
		
	}

}
