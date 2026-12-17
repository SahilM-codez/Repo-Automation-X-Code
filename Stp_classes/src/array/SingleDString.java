package array;

public class SingleDString {
	/*
	 * for → Starts the loop. String → Specifies that each value is a String. 
	 * k → A temporary variable that holds one array element at a time. 
	 * : → Means "from".
	 * name → The array from which values are taken.
	 */
	public static void main(String[] args) {
		// if we miss any index then it shows null as by default value of the datatype.

		String[] name = new String[7];

		name[0] = "Alex";

		name[2] = "Rea";
		name[3] = "Stephnie";
		name[4] = "Brock";
		name[5] = "Daniel";
		name[6] = "Roman";

		for (String k : name) {
			System.out.println(k);
		}
		System.out.println("The length of String array is : " + name.length);
		System.out.println("The length of index of 6 is  " + name[6]);

		System.out.println("----------------------for loop-------------------------------");
		
		for(int i = 0; i<name.length;i++) {
			System.out.println(name[i]);
			
		}
		
	}
 
}
