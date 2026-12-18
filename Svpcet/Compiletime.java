package Svpcet;
class Calculator{
	void add(int a) {
		System.out.println(a);
	}
	void Decimal(float b) {
		System.out.println(b);
	}
	void Name(String c) {
		System.out.println(c);
	}
}

public class Compiletime {
	public static void main(String[] args) {
		Calculator c=new Calculator();
		c.add(10);
		c.Decimal(1.2f);
		c.Name("Pavan");
	}

}
