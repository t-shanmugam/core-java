package svpcet;
interface Animal2{
	void sound();
		void eat();
}
class Dog2 implements Animal2{
	public void sound() {
		System.out.println("dog barks");
	}
	public void eat() {
		System.out.println("dog eats biryani");
	}
}
public class Interface {
	public static void main(String[] args) {
		Dog2 d=new Dog2();
		d.sound();
		d.eat();
	}

}
