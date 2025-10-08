package in.Array.Program19;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearchDemoV6 {
	
	public static void main(String[] args) {

		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter the size of an array");

			int size = sc.nextInt();

			int a[] = new int[size];

			System.out.println("Enter " + size + " elements");

			for (int i = 0; i < size; i++) {

				a[i] = sc.nextInt();
			}

			Arrays.sort(a);
			
			System.out.println("Arrays After Sorting : ");
			
			for(int a1 : a) {
				
				System.out.print(a1 + " ");
				
			}
			System.out.println(" ");
			
			System.out.println("Enter the element to search: ");

			int key = sc.nextInt();
			
			System.out.println("Enter Starting location: ");

			int start = sc.nextInt();
			
			System.out.println("Enter ending location: ");

			int end = sc.nextInt();

			
			System.out.println("Index using predefined Method: "
					+ Arrays.binarySearch(a,start ,end, key));

		}

	}

}
