class TestCase3 {
	
	public static void main(String []s) {
		System.out.println(s);
	}
}

//Assignemnt type through MessageSend

class Roger {
	
	public int bar() {
		int b;
		b = 20;
		return b;
	}
	
	public boolean foo() {
		return true;
	}
}

class Djo {
	
	Roger r;
	
	public int check() {
		
		int x;
		boolean y;
		
		y = r.foo();
		x = r.bar();
		y = r.bar();
		x = r.foo();
		
		return 10;
	}
}