package svpcet;

public class overloading {
	static void dog() {
		System.out.println("hello");
	}
	static void dog(int a,int b) {
		System.out.println("hi");
	}
	static void dog(int d,float c) {
		System.out.println("bye");
	}
	public static void main(String[] args) {
		dog();
		dog(16,14);
		dog(10,29f);
	}

}
