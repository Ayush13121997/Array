package in.Array.Program15;

import java.util.Arrays;

public class SortArrayUsingArraysSortDesc {

	public static void main(String[] args) {

		int[] arr = { 453, 12, 324, 111, 2, 76 };

		System.out.println("Arrays Before Sorting : ");

		for (int a : arr) {
			System.out.print(a + " ");
		}
		System.out.println(" ");

		System.out.println("Arrays After Sorting : ");
		
		Arrays.sort(arr);
		
		for(int i = arr.length -1 ; i >= 0 ;i--) {
			System.out.print(arr[i] + " ");
		}

	}

}
