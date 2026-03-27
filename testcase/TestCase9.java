class TestCase9 {
	
	public static void main(String []s) {
		System.out.println(s);
	}
}

// inside expression operation type

class Roger {
	
	public int bar() {
		int []arr;
		boolean c;
		boolean d;
		int a;
		int b;
		Roger r;
		
		b = 20;
		c = true;
		d = false;
		a = 10;
		
		a = a + b;
		a = a - b;
		a = b * a;
		
		// Type errors ahead
		
		b = a + c;
		c = a * b;
		b = a + r;
		r = a * b;
	
		return 0;
	}	
}

