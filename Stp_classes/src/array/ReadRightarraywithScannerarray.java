package array;

import java.util.Arrays;
import java.util.Scanner;

public class ReadRightarraywithScannerarray {
	public static void main(String[] args) {

		int[] a = new int[5];

		Scanner sc = new Scanner(System.in);

		// for loop

		for (int i = 0; i < a.length; i++) { /// use i < a.length. This makes your code reusable if you change the array
												// size later.
			/// a.length gives the total number of elements in an array

			System.out.println("Enter value of indexes : " + i);
			a[i] = sc.nextInt();

		}
		System.out.println("Printing an arrays as : " + Arrays.toString(a)); ///prints all array elements

	}

}
