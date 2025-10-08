package in.Array.Program12;

public class MinMaxElement {
	
	public static void main(String[] args) {
		
		int[] arr = {3,6,2,11,43};
		
		int min = arr[0];
		int max = arr[0];
		
		for(int a : arr) {
			if(min > a) {
				min = a;
			}
			if(max< a) {
				max = a;
			}
			
		}
		System.out.println("The Minimum element in an Array is :  " + min);
		System.out.println("The Maximum element in an Array is :  " + max);
		
	}
}
