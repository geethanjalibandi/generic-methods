package corejava;
class Box<T,U> {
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
public class generic {
	public  static void main(String[] args) {
		Box<Integer,String> b1=new Box<>();
		b1.setValue(100,"chandan");
		System.out.println(b1.getValue());
		Box<String,Integer> b2=new Box<>();
		b2.setValue("chandan",400);
		System.out.println(b2.getValue());
	}
}

