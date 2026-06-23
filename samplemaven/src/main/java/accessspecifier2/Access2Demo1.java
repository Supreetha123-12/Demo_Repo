package accessspecifier2;

import accessspecifier1.Access1Class1;

public class Access2Demo1 extends Access1Class1 {

	public static void main(String[] args) {
		Access1Class1 obj5=new Access1Class1();
	
		Access2Demo1 obj4 =new Access2Demo1();
		obj4.name();
		obj4.proname();
		//outside the package possible methods are public and protected
		
		

	}

}
