class TestCase16 {
	
	public static void main(String []s) {
		System.out.println(s);
	}
}

// Allocation Expression Type

class Roger {
	
	int x;
	TestCase16 obj;
	
	public int bar() {
		int []arr;
		boolean c;
		boolean d;
		int a;
		int b;
		Roger r;
		
		a = 10;
		c = true;
		
		r = new Roger();
		
		// Type Error Ahead
		
		a = new Roger();
		//r = new arr();
		//d = new Roger();
		
		return 0;
	}	
}

