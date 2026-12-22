package project1;
import java.util.*;
public class Linkedhashmap {
	public static void main(String[] args) {
		Map<Integer,String> s=new LinkedHashMap<>();
		s.put(101,"Pavan");
		s.put(102,"Deva");
		s.put(103,"Purush");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("Purush"));
		System.out.println(s.size());
		s.remove(101);
		System.out.println(s);
		s.replace(102,"Shannu");
		System.out.println(s);
	}
}
