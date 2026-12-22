package project1;
import java.util.*;

public class Linkedhashmap1 {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> students=new LinkedHashMap<>();
		students.put(101,"Pavan");
		students.put(102,"Kumar");
		students.put(103,"Kiran");
		students.put(104,"Priya");
		Object[] keys=students.keySet().toArray();
		for(int i=0;i<keys.length;i++) {
			Integer key=(Integer)keys[i];
			String value=students.get(key);
			System.out.println("Id" + key + "Name" + value);
		}
	}

}
