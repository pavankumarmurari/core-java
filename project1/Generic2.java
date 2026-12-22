package project1;
class Table<T,U>{
	private T value;
	private U name;
	public void setValue(T value,U name) {
		this.value=value;
		this.name=name;
	}
	public T getValue() {
		return value;
	}
	public U getname() {
		return name;
	}
}

public class Generic2 {
	public static void main(String[] args) {
		Table<Integer,String> b1=new Table<>();
		b1.setValue(100,"Pavan");
		System.out.println(b1.getValue());
		Table<String,Integer> b2=new Table<>();
		b2.setValue("Pavan",4000);
		System.out.println(b2.getValue());
	}

}
