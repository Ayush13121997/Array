package in.Array.Program16;

import java.util.Arrays;
import java.util.Scanner;

public class MinMaxElementDemo {

	public static void main(String[] args) {

		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter the array Size : ");

			int i, n = sc.nextInt();

			int a[] = new int[n];

			System.out.println("Enter n elements : ");
			
			for(i = 0 ; i < n ; i++ ) {
				
				a[i] = sc.nextInt();
				
			}
			
			Arrays.sort(a);
			
			System.out.println("Min Element is : " + a[0]);
			
			System.out.println("Max Element is : " + a[n-1]);
			
			sc.close();
		}

	}

}
