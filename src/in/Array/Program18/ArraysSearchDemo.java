package in.Array.Program18;

import java.util.Scanner;

public class ArraysSearchDemo {
	
	public static void main(String[] args) {
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter the size of an array");
			
			int size = sc.nextInt();
			
			int a[] = new int[size];
			
			System.out.println("Enter " + size + " elements" );
			
			for(int i = 0 ; i < size ; i++) {
				
				a[i] = sc.nextInt();
			}
			
			System.out.println("Enter the element to search: ");
			
			int key = sc.nextInt();
			
			int index = -1;
			
			for(int j = 0 ; j < size ; j++) {
				if(a[j] == key) {
					
					index = j ;
					break;
					
				}
			}
			
			System.out.println("Index of the element is: " + index);
		}
		
	}

}
