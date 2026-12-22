package project1;
import java.util.*;
public class Linkedlist {
	public static void main(String[] args) {
		LinkedList<String> play=new LinkedList<>();
		play.add("Pavan");
		play.add("Kumar");
		play.add("Name");
		play.addFirst("ADD");
		play.addLast("LAST");
		System.out.println(play);
		play.removeFirst();
		play.removeLast();
		System.out.println(play);
	}

}
