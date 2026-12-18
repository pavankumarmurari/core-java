package Svpcet;
import java.util.*;

public class List {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("Pavan");
		s.add("Archana");
		s.add("Priya");
		s.add("Rohit");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(1, "kiran");
		System.out.println("students"+s);
		s.remove("priya");
		System.out.println("student"+s);
		System.out.println("size"+s.size());
		System.out.println("Is Pavan present"+s.contains("Pavan"));
	}

}
