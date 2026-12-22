package project1;
import java.util.*;

public class Treeset {
	public static void main(String[] args) {
		TreeSet<Integer> marks=new TreeSet<>();
		marks.add(20);
		marks.add(30);
		marks.add(60);
		marks.add(80);
		marks.add(90);
		System.out.println(marks);
		marks.first();
		marks.last();
		marks.higher(60);
		System.out.println(marks.first());
		System.out.println(marks.last());
		System.out.println(marks.higher(60));
	}

}
