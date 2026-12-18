package Svpcet;
interface Calculator1{
	double add();
	double sub();
}
class Are implements Calculator1{
	public double add(double a,double b) {
		return a+b;
	}
	public double sub(double a,double b) {
		return a-b;
	}
	public double add() {
		return 0;
	}
	public double sub() {
		return 0;
	}
}