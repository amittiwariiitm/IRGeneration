class TestCase8 {
	
	public static void main(String []s) {
		System.out.println(new Roger().bar());
	}
}

// While expression type

class A {
	int y;
	public int foo() {return 0;}
	public int bar() {return 0;}
}
class Roger extends A {
	int a;
	int x;	
	public int bar() {
		int []b;
		boolean c;
		int a;
		
		this.a = 10;
		b = new int[2];
		b[0] = 2;
		b[1] = 4;
		
		while(b) {
			System.out.println(b[0]);
		}
		
		return 0;
	}	
}

