package svpcet;
abstract class Animal1{
	abstract void sound();
	void eat() {
		System.out.println("animal is eating");
	}
}
class Dog1 extends Animal1{
	@Override
	void sound() {
		System.out.println("Dog braks");
	}
}
class Cat1 extends Animal1{
	@Override
	void sound() {
		System.out.println("Cat meows");
	}
}
public class Abstract {
	public static void main(String[] args) {
		Dog1 d=new Dog1();
		d.sound();
		Cat1 c=new Cat1();
		c.sound();
	}

}
