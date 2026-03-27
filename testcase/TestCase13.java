class TestCase13 {
	
	public static void main(String []s) {
		System.out.println(s);
	}
}

// 

class Roger {
	
	public int bar() {
		int b;
		b = 20;
		return b;
	}
	
	public boolean foo(int x, boolean y) {
		return true;
	}
}

class Djo {
	
	Roger r;
	
	public int check() {
		
		int x;
		boolean y;
		
		y = r.foo(10,true);
		
		// Type Error Ahead
		
		//y = r.foo(10);
		//y = r.foo(10,20);
		//y = r.foo(10,20,false);
		//y = r.foo();
		//x = r.bar(10);
		//x = r.bar(true);
		
		return 10;
	}
}