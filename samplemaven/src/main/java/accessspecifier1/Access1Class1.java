package accessspecifier1;

public class Access1Class1 {
	public void name()
	{
		System.out.println("My Name is Supreetha");
	}
	private void pvtname()
	{
		System.out.println("inside private");
	}
	protected void proname()
	{
		System.out.println("inside protect");
	}
	void dfname()
	{
		System.out.println("inside default");
	}

	public static void main(String[] args) {
		
		Access1Class1 obj=new Access1Class1();
		obj.name();
		obj.pvtname();
		obj.proname();
		obj.dfname();

	}

}
