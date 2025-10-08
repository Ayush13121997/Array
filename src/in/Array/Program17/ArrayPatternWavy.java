package in.Array.Program17;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayPatternWavy {

	public static void main(String[] args) {

		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter array size:");
			
			int t, i, n = sc.nextInt();
			
			int a[] = new int[n];
			
			System.out.println("Enter " + n + " elements...");
			
			for (i = 0; i < n; i++)
				
				a[i] = sc.nextInt();
			
			Arrays.sort(a);
			
			for(int a1 : a) {
				System.out.print(a1 + " ");
			}
			
			System.out.println(" ");
			
			System.out.print(a[0] + " ");
			
			for (i = 1; i < n - 1; i = i + 2) {
				
				t = a[i];
				
				a[i] = a[i + 1];
				
				a[i + 1] = t;
				
				System.out.print(a[i] + " " + a[i + 1] + " ");
			}
			
			if (n % 2 == 0)
				
				System.out.print(a[i]);
		}
	}

}
