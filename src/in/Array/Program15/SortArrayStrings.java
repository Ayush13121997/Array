package in.Array.Program15;

import java.util.Arrays;

public class SortArrayStrings {

	public static void main(String[] args) {

		char[]  arr = { 'a', 'z', 'b', 'c', '1', 'm' , '3','d','2' };//azbc1m3d2

		System.out.println("Arrays Before Sorting : ");

		for (char ch : arr) {
			System.out.print(ch + " ");
		}
		System.out.println(" ");

		System.out.println("Arrays After Sorting : ");
		
		Arrays.sort(arr);
		
		for (char ch : arr) {
			System.out.print(ch + " ");
		}

	}

}
