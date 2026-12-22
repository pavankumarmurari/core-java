package project1;
class Dog<T>{
	private T value;
	public void setValue(T value) {
		this.value=value;
	}
	public T getValue() {
		return value;
	}
}

public class Generic1 {
	public static void main(String[] args) {
		Box<Boolean> b1=new Box<>();
		b1.setValue(true);
		System.out.println(b1.getValue());
	}

}

