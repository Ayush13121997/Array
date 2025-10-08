package in.Array.Program14;

import java.util.Scanner;

//Program to replace given location with new element

public class ReplaceOldElementWithNew {

	public static void main(String[] args) {
		
		int[] arr = {12,12,34,56,674,1,54};
		
		System.out.println("Array Before Updation :");
		
		for( int a : arr) {
			System.out.print(a + " ");
		}
		System.out.println("");
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Index :");
		
		int index = sc.nextInt();
		
		System.out.println("Enter the new Value :");
		
		int newValue = sc.nextInt();
		
		if(index >= 0 && index > arr.length) {
			System.out.println("ArrayIndexOutOfBoundException");
			
			return;
		}
		else {
			arr[index] = newValue;
		}
		
		System.out.println("Array After Updation :");
		for(int a1 : arr) {
			System.out.print(a1 +" ");
		}

	}

}
