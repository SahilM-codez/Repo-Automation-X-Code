package array;

public class MultiDwithoutallocatingmemory {

	public static void main(String[] args) {

		// without allocating memory

		int a[][] = { { 1, 4 }, { 2, 7 }, { 1, 5 } };

		// for nested loop

		for (int i = 0; i < a.length; i++) { //a.length for bigger values     //(int i = 0; i < 3; i++) 
			                                           // (int j = 0; j < 2; j++)
			for (int j = 0; j < a.length-1; j++) {

				System.out.print(a[i][j] + " ");
			
		}
		System.out.println();
	}

}
}
