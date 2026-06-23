package inheritance;

public class Hierchichild1 extends HierchiParent {
	public void show()
	{
		System.out.println("out put from child1");
		add (10,20);
	}

	public static void main(String[] args) {
		Hierchichild1 obj=new Hierchichild1();
		obj.show();
		
		

	}

}
