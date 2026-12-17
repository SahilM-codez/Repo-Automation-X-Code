package ScannerClass;

import java.util.Scanner;

public class scanner_String {

	public static void main(String[] args) {  ///Scanner → Class name.

											///sc → Reference variable.

                                             ///new Scanner(System.in) → Creates a Scanner object.
                                             

		Scanner sc = new Scanner(System.in);  //sc is just reference variable
		
		System.out.println("enter first string ");
		String a = sc.nextLine();                     ///sc.nextLine(); waits for the user to enter a line
		System.out.println("Enter second string ");
		
		String b = sc.nextLine();

		System.out.println(a.concat(" " + b)); /// ( a.concat(" "+b));
	}

}
