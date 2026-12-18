package svpcet;
interface Calculator1{
	double add(double a,double b);
	double sub(double a,double b);
	double mul(double a,double b);
	double div(double a,double b);
}
class Cal implements Calculator1{
	public double add(double a,double b) {
		double ans=a+b;
		return ans;
	}
	public double sub(double a,double b) {
		double ans=a-b;
		return ans;
}
	public double mul(double a,double b) {
		double ans=a*b;
		return ans;
	}
	public double div(double a,double b) {
		double ans=a/b;
		return ans;
	}
}
public class calculator {
	public static void main(String[] args) {
		Cal c=new Cal();
		double a=c.add(18.6,2.4);
		double s=c.sub(18.6,2.4);
		double m=c.mul(18.6, 2.4);
		double d=c.div(18.6, 2.4);
		
		System.out.println(a);
		System.out.println(s);
		System.out.println(m);
		System.out.println(d);
	}

}
