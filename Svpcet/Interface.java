package Svpcet;
interface Animal3{
	void sound();
	void eat();
}
class Dog3 implements Animal3{
	public void sound() {
		System.out.println("Dog barks");
	}
public void eat() {
	System.out.println("Dog is eating biryani");
}
}
	

public class Interface {
	public static void main(String[] args) {
		Dog3 c=new Dog3();
		c.sound();
		c.eat();
	}

}
