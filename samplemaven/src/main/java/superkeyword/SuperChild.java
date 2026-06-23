package superkeyword;

public class SuperChild extends SuperParent{
	int age=20;
	void display()
	{
		System.out.println("Method output from child class");
	}
	SuperChild()
	{
	super();
	System.out.println("Constructor from child class");
	}
	void show() {
		System.out.println("Parent age"+super.age);
		System.out.println("Child age"+age);
		display();
		super.display();
		
		
	}

	public static void main(String[] args) {
		SuperChild obj=new SuperChild();
		obj.show();
	}

}
