package inheritance;

public class MultiChild extends MultiParent {
	public void print()
	{
		System.out.println("output from child class");
		show();
		display();
	}

	public static void main(String[] args) {
		MultiChild obj=new MultiChild();
		obj.print();
		

	}

}

/* create constructor in parent and childclas,   main methodin parent class and invoke every parent from child class*/