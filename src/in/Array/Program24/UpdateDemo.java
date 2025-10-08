package in.Array.Program24;

public class UpdateDemo {

	public static int[] updateElementAtLocation(int[] a, int location , int element) {

		if(location >=0 && location < a.length) {
			a[location] = element;
		}
		
		return a;
	}

	public static int[] updateBasedOnElement(int[] a, int oldElement, int newElement) {

		for(int i = 0 ; i<a.length ; i++) {
			
			if(a[i] == oldElement) {
				a[i] = newElement;
			}
		}
		
		return a;
	}

}
