package in.Array.Program13;

import java.util.Scanner;

public class ReplaceOldWithNewElementSecondOcc {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int[] arr = { 35, 65, 123, 35, 43, 125, 35 };

		System.out.println("Arrays Elements Before Update : ");

		for (int a : arr) {
			System.out.print(a + " ");
		}
		System.out.println("");

		System.out.println("Enter old Element : ");

		int oldElement = sc.nextInt();

		System.out.println("Enter New Element : ");

		int newElement = sc.nextInt();

		System.out.println("Arrays Elements After Update : ");

		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == oldElement) {
				count++;
				if(count ==2) {
					arr[i] = newElement;
				}
			}
		}

		for (int a : arr) {
			System.out.print(a + " ");
		}
	}

}
