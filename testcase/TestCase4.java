class TestCase4 {
	
	public static void main(String []s) {
		System.out.println(s);
	}
}

// Method called not present

class Roger {
	
	public int bar() {
		int b;
		b = 20;
		return b;
	}
	
	public boolean foo() {
		return false;
	}
}

class Djo extends Roger {
	
	public int check() {
		
		Djo d;
		int x;
		boolean y;
		
		y = d.foo();
		x = d.car();
		
		return 0;
	}
}