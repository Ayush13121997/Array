package in.Array.Program17;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayPatternDemo {
	
	public static void main(String[] args) {
		
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter the size of the array : ");
			
			int i, n = sc.nextInt();
			
			int a[] = new int[n];
			
			System.out.println("Enter " + n + " elements : ");
			
			for(i=0 ; i<n ;i++) {
				
				a[i] = sc.nextInt();
				
			}
			
			Arrays.sort(a);
			
			for(int a1 : a) {
				System.out.print(a1 + " ");
			}
			
			System.out.println(" ");
			
			int low , high ;
			
			low = 0 ;
			
			high = n-1;
			
			while(low < high) {
				
				System.out.print(a[low] + " " + a[high]);
				
				low++;
				
				high--;
				
				System.out.print(" ");
			}
		}
		
		
	}

}
