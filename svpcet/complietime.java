package svpcet;
class calculator{
	void add(int a) {
		System.out.println(a);
	}
void add(int a,int b) {
	System.out.println(a+b);
}
void add(int a,int b,int c) {
	System.out.println(a+b+c);
}
}
public class complietime{
	public static void main(String[] args) {
		calculator c=new calculator();
		c.add(10);
		c.add(10,20);
		c.add(10,20,30);
	}
}
