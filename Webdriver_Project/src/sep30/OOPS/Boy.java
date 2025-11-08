package sep30.OOPS;

public class Boy extends Human{
	//child class
public void eat() {
	//overriding Method
	System.out.println("Boy is Eating and drinking Water");
}
	public static void main(String[] args) {
		Boy obj = new Boy();
		obj.eat();
	}

}
