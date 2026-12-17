package array;

public class SingleDimensional {
//dataType[] arrayName = new dataType[size];
	public static void main(String[] args) {

		//int[] a = new int[5];
		int a[]  = new int[5];

		a[0] = 10;
		a[1] = 20;
		a[2] = 30;
		a[3] = 40;
		a[4] = 50;
		
		// for each loop
		
		for (int i : a) {
			System.out.println(i);
			

		}
		System.out.println("------------using for loop------------------- ");
		
		for( int j=0; j<5; j++) {
		
			System.out.println(a[j]);

	}
		
		System.out.println("the length of an array is : "+a.length);
		
		System.out.println("The position of an array is :"+a[3]);
}
}