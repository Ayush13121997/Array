package in.Array.Program15;

import java.util.Arrays;

public class SortArrayUsingCustomizeArraysSort {

	public static void main(String[] args) {

		int[] arr = { 453, 12, 324, 111, 2, 76 };

		System.out.println("Arrays Before Sorting : ");

		for (int a : arr) {
			System.out.print(a + " ");
		}
		System.out.println(" ");

		System.out.println("Arrays After Sorting : ");
		
		Arrays.sort(arr,0,arr.length/2);
		
		for (int a : arr) {
			System.out.print(a + " ");
		}

	}

}
