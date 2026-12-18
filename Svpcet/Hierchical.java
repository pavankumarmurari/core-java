package Svpcet;
class Animal {
	void run() {
		System.out.println("Running");
	}
}
class Cat extends Animal{
	void meow() {
		System.out.println("Eating");
	}
}
class Dog extends Animal{
	void sleep() {
		System.out.println("Sleeping");
	}
}
public class Hierchical{
	public static void main(String[] args) {
		Cat b=new Cat();
		Dog c=new Dog();
		b.run();
		c.run();
		b.meow();
		c.sleep();
	}
}
