package svpcet;
class Animal{
	void animal() {
		System.out.println("Animals");
	}
}
class Dog extends Animal{
	void dog() {
		System.out.println("Dog");
	}
}
class Cat extends Animal{
	void cat() {
		System.out.println("Cat");
	}
}
public class Hierarchical{
	public static void main(String[] args) {
		Dog d=new Dog();
		d.animal();
		d.dog();
		
		Cat c=new Cat();
		c.animal();
		c.cat();
		
	}
}
