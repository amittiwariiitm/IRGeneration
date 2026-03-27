class TestCase16 {
	
	public static void main(String []s) {
		System.out.println(s);
	}
}

// Not Expression Type


class Roger {
	
	public boolean car() {
		return true;
	}
	
		
}

class Djo extends Roger{
	
	public int foo() {
		return 20;
	}
	
}

class Murray extends Djo{
	
	public int bar() {
		int []arr;
		boolean c;
		boolean d;
		boolean e;
		int a;
		int b;
		Roger r;
		Murray m;
		
		a = 10;
		c = true;
		b = 34;
		m = new Murray();
		
		d = !(c);
		c = !(a<b);
		d = !(d&c);
		e = !(m.car())
				
		// Type Error Ahead
		
		//d = !(r);
		//c = !(a+b);
		//d = !(a&c);
		//e = !(m.foo());
				
		return 0;
	}
	
}


