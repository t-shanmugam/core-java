package svpcet;
//runtime ploymorphism
class X{
	void sound(){
		System.out.println("animal makes sound");
	}
}
class Y extends X{
	@Override
	void sound(){
		System.out.println("Dog braks");
	}
}
class Z extends X{
	@Override
	void sound(){
		System.out.println("Cats meows");
	}
}

public class runtime{
	public static void main(String[] args) {
		X a;
		a=new Y();
		a.sound();
		a=new Z();
		a.sound();
	}

}
