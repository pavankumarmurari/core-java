package Svpcet;

 class All{
	 int num=10;
	 void show() {
		 System.out.println("Parent class");
	 }
}
 class Bll extends All{
	 void display() {
		 System.out.println(super.num);
	 }
 }
 public class Superkeyword{
	 public static void main() {
		 Bll b=new Bll();
		 b.display();
	 }
 }
