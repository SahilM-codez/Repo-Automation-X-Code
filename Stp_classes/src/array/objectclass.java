package array;

public class objectclass {
//Class Object is the root of the class hierarchy. Every class has Object as a superclass. 
//All objects, including arrays, implement the methods of this class.

	public static void main(String[] args) {
		Object b[] = { 12, 14.74f, 'n', "String", 47.5 };

		// enchance loop

		for (Object x : b) {  

			System.out.println(x);
		}

	}

}
