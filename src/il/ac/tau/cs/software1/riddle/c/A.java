package il.ac.tau.cs.software1.riddle.c;

/**
 * Question 9: change only the signatures of the methods and the declarations of the fields.
 * Do not change the code inside the methods, the names of the methods, or the value of k.
 */
public class A {
	
	private int k = 1;
	private static int l; // Static methods need to access this shared field.
	
	public A(int l) {
		this.l=l;
	}
	
	public int getK() {
		return k;
	}
	
	public int getL() {
		return l;
	}

	public static int getFirst() { // B calls this as A.getFirst(), without an instance.
		System.out.println("001");
		return 1;
	}
	
	private static int getFirst(int i) {
		System.out.println("002");
		return -10;
	}

	public static int getSecond() { // B needs this to be public, static, and int for j += A.getSecond().
		System.out.println("003");
		return 1;
	}
	
	public static int getSecond(int i) {
		System.out.println("004");
		return l+i;
	}

	public static int getThird() { // B calls this as A.getThird(); static l lets it return l.
		System.out.println("005");
		return l;
	}

	public int getThird(int i) { // The method returns the int field k.
		System.out.println("006");
		return k;
	}
	
	public int getForth() { // B calls this through an A instance, so it must be public and non-static.
		System.out.println("007");
		return getForth(0);
	}
	
	public static int getForth(int i) {
		System.out.println("008");
		return l+i;
	}

}
