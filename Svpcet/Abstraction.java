package Svpcet;
abstract class Animal2{
abstract void sound();
	void eat() {
	System.out.println("Animal is eating");
}
}
class Dog2 extends Animal2{
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
}
class Cat2 extends Animal2{
	@Override
	void sound() {
		System.out.println("Cat meows");
	}
}

public class Abstraction {
	public static void main(String[] args) {
		Dog2 a=new Dog2();
		a.sound();
		Cat2 c=new Cat2();
		c.sound();
		a.eat();
		c.eat();
	}

}