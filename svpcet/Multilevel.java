package svpcet;
class S{
	void run() {
		System.out.println("running");
	}
}
class P extends S{
void stop() {
	System.out.println("stopped");
    }
}
class C extends P{
	void dance() {
		System.out.println("dancing");
	}
}
public class Multilevel{
public static void main(String[] args) {
	C c=new C();
	c.run();
	c.stop();
	c.dance();
}
}

