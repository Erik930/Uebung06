package h3;

public class H3_main {

public static void main (String [] args) {
	
		
		int [] a = {1,2,3}, b = {1,2,4}, c = {1,3,2}, d = {1,2}, e = {1,2,3}, f = {1,1,2};  
		System.out.print(compareArraysVal(a, c));
		
		
	}
		public static boolean compareArraysVal (int a [], int b []) {
			
			if (a.length != b.length) {
				return false;
			}
			int[] visited = new int[a.length];
		
			for (int i = 0; i < a.length; i++){
				int countA = 0;
		        int countB = 0;
		        
				for (int x : a) {
				if (x == a[i]) countA++;
				}  
				
				for (int x : b) {
		            if (x == a[i]) countB++;
		        }
				if (countA != countB) return false;
				
			}
		return true;
			
		}
 		
	}

