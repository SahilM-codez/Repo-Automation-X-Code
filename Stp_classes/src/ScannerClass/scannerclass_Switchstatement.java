package ScannerClass;

import java.util.Scanner;

public class scannerclass_Switchstatement {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter first character");

		char ch = sc.next().charAt(0);

		switch (ch) {
		case 'A':
			System.out.println("Apple");
			break;
			
			default :
				System.out.println(" Invalid character");
				
		}
		sc.close();

	}

}
