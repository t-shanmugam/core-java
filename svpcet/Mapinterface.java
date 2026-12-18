package svpcet;
import java.util.*;
public class Mapinterface {
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"sagar");
		s.put(102,"ganesh");
		s.put(103,"pavan");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("pavan"));
		System.out.println(s.size());
		s.remove(103);
		System.out.println(s);
	}

}
