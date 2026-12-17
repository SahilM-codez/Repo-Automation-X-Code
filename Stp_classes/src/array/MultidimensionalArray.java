package array;

public class MultidimensionalArray {

	public static void main(String[] args) {
		// by allocating memory
		// 2 rows--- and ---- 3 columns

		int[][] a = new int[2][3];

		// rows -- index -- 0 to 1 -- outer loop
		// columns --index -- 0 to 2 -- inner loop

		a[0][0] = 12;
		a[0][1] = 14;
		a[0][2] = 25;

		a[1][0] = 21;
		a[1][1] = 22;
		a[1][2] = 14;

		// nested loop --outer loop --rows inner column

		for (int i = 0; i < 2; i++) {
		

		for (int j = 0; j < 3; j++)
		{

			System.out.print(a[i][j]+" ");

		}
		System.out.println();
		
		}
	}
}

