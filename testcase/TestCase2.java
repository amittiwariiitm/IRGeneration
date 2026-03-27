class TestCase2 {
	
	public static void main(String []s) {
		System.out.println(s);
	}
}

//Ret Type & declared type of method 

class Roger {
	
	public int bar() {
		int b;
		b = 20;
		return b;
	}
	
	public boolean foo() {
		int a;
		a=10;
		return a;
	}
}

class Djo {
	
	Roger r;
	
	public int check() {
		
		int x;
		boolean y;
		
		y = r.foo();
		return 10;
	}
}