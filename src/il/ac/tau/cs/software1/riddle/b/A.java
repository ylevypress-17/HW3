package il.ac.tau.cs.software1.riddle.b;

/**
 * Question 8: complete the code of printA, printA2 and printA3,
 * without changing B and C.
 */
public class A {

	private B b;

	public A(B b) {
		this.b = b;
	}

	public static void printA(B b) {
		// The constructor calls B's private methodC on the original b, s can be any arbitrary string. methodC prints that object's s1.
		new B(b, "");
	}

	public void printA2() {
		B.foo(b); // foo can call B's private methodD, which prints b's s2.
	}

	public static void printA3(A a) {
		a.b.methodB(a.b); // A can access its own private field on any A object, methodB ignores its argument and prints the receiver's s3.
	}
	
}
