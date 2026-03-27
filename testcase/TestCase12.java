class TestCase12 {
	
	public static void main(String []s) {
		System.out.println(s);
	}
}

// Inside conditional exp type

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
		arr[0] = a;
		
		d = d & c;
		c = b < a;
		
		// Type Errors Ahead
		
		//c = c < b;
		//b = c & d;
		//c = a & r;
		//r = new int[0] & c;
		//r = arr & c;
		
			
		return 0;
	}	
}

