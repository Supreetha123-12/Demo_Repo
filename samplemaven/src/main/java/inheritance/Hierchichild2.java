package inheritance;

public class Hierchichild2 extends HierchiParent {
	public void print()
	{
		System.out.println("output from child2");
		add(10,20);
	}

	public static void main(String[] args) {
		Hierchichild2 obj1=new Hierchichild2();
		obj1.print();
		
		

	}

}
