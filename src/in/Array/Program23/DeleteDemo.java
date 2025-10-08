package in.Array.Program23;

public class DeleteDemo {

	public static int[] deleteAtLocation(int[] a, int location) {
		
		int k=0, b[] = new int[a.length-1];
		
		for(int i = 0 ; i < a.length ; i++) {
			
			if(i == location) {
				continue;
			}
			
			b[k++] = a[i];
		}		
		return b;
	}

	public static int[] deleteAllElements(int[] a) {
		
		int b[]= new int[0];
		
		return b;
	}

	public static int[] deleteElement(int[] a, int element) {

		int k=0 ,b[] = new int[a.length-1];
		
		for(int i = 0 ; i < a.length ;i++) {
			if(a[i] == element) {
				continue;
			}
			b[k++] = a[i];
		}
		
		return b;
	}
}
