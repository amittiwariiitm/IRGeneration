class TestCase6 {
	
	public static void main(String []s) {
		System.out.println(s);
	}
}

// Array Assignment LHS type = RHS type

class Roger {
	
	public int bar() {
		int []b;
		boolean c;
		int a;
		
		a = 0;
		c = true;
		b = new int[5];
		b[a] = a;
		b[c] = a;
		b[a] = c;
		
		return 0;
	}	
}

