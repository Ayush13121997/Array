package in.Array.Program13;

import java.util.Scanner;

public class ReplaceOldWithNewElementLastOcc {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int[] arr = {35,65,123,35,43,125,0};
		
		System.out.println("Arrays Elements Before Update : " );
		
		for(int a : arr) {
			System.out.print(a + " ");
		}
		System.out.println("");
		
		System.out.println("Enter old Element : " );
		
		int oldElement = sc.nextInt();
		
		System.out.println("Enter New Element : " );
		
		int newElement = sc.nextInt();
		
		
		System.out.println("Arrays Elements After Update : " );
		
		for(int i = arr.length -1 ; i>=0 ; i--) {
			if(arr[i] == oldElement) {
				
				arr[i] = newElement;
				break;
			}
		}
		
		for(int a : arr) {
			System.out.print(a + " ");
		}
	}

}
