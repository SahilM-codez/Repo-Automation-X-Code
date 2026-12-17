package array;

public class DuplicatenumberInarray {

	public static void main(String[] args) {
		int[] a = { 300, 700, 400, 300, 900, 400, 800, 200, 500, 900, 400, 300, 200, 300, 700, 800 };
		
		int num = 300;
		int count = 0;
		
		for (int  values : a) {
			
			if ( values == num) {
				
				count ++;
			}
		}
		System.out.println(count);

	}

}
