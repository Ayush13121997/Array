package in.Array.Program20;

import java.util.Arrays;
import java.util.Scanner;

public class ArraysToStringDemo {

	public static void main(String[] args) {

		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter the size of an Array:");

			int size = sc.nextInt();

			int a[] = new int[size];

			System.out.println("Enter " + size + " Elements : ");

			for (int i = 0; i < size; i++) {

				a[i] = sc.nextInt();
			}

			System.out.println(Arrays.toString(a));
		}

	}

}
