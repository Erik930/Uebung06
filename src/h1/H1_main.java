package h1;

public class H1_main {

	
	public static void main (String [] args) {
		
		int [] a = {1,2,3,4}, b = {4,3,2,1}, c = {2,4,6}, d = {6,4,9};  
		System.out.print(isMirrorArray(b, a));
		
		
	}
		public static boolean isMirrorArray (int a [], int b []) {
			
			if (a.length != b.length) {
				return false;
			}
			for (int i = 0; i < a.length; i++) {
				if (a [i] != b[b.length - 1 - i]) {
				return false;
				}
				
			}
		return true;
			
		}
 		
	}
	

