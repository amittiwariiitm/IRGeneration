class TestCase10 {
	
	public static void main(String []s) {
		System.out.println(s);
	}
}

// Array allocation type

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
		
		arr[b] = 34;
		a = arr[b];
		
		// Type Errors Ahead
		
		a = arr[c];
		b = arr[r];
		r = arr[a];
		
		
		
		
		
		
		
		return 0;
	}	
}

