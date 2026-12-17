package array;

public class SingleDwithoutallocation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		float[] percentage = { 23.6f, 65.4f, 78.7f, 25.1f };

		for (float i : percentage) {

			System.out.println(i);

			System.out.println("----------------------for loop---------------");

			for (int a = 0; a < percentage.length; a++)
			System.out.println(percentage[a]);

		}

	}

}
