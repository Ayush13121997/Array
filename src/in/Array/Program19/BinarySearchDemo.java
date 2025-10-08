package in.Array.Program19;

public class BinarySearchDemo {

	public static int binarySearch(int[] a, int key) {
		
		int index = -1 ;
		
		int l = 0 , h = a.length-1  , mid;
		
		while(l <= h) {
			
			mid = (l+h)/2 ;
			
			if(a[mid] == key) {
				
				return mid;
			}
			else if(a[mid] < key) {
				
				l = mid + 1;
				
			} else {
				
				h = mid - 1;
				
			}
			
		}
		
		return index;
	}

}
