package ScannerClass;

import java.util.Scanner;

public class scanner_Char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner hp = new Scanner(System.in);
		 System.out.println(" Enter the No : ");
		 
		 int a = hp.nextInt();
		 
		 System.out.println(" The table of 4 is ");
		 
		 for(int b =1; b<=10; b++) {
			 
			 System.out.println( a*b );
		 }
		
	}

}
