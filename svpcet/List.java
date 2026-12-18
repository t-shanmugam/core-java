package svpcet;
import java.util.*;
public class List {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("sagar");
		s.add("shanmugam");
		s.add("pavan");
		s.add("name");
		s.add("rohith");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(1, "shanmugam");
		System.out.println("students"+s);
		s.remove("name");
		System.out.println("student"+s);
		System.out.println("size"+s.size());
		System.out.println("is sagar present"+s.contains("sagar"));
	}

}
