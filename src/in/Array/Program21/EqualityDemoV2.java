package in.Array.Program21;

import java.util.Arrays;

public class EqualityDemoV2 {
	
	public static void main(String[] args) {
		
		int a[] = {10,20,30};

		int b[] = {10,20,30};
		
		int c[] = {20,30,10};
		
		int d[] = {30,40,50};
		
		System.out.println(Arrays.equals(a, b));
		
		System.out.println(Arrays.equals(a, c));
		
		System.out.println(Arrays.equals(a, d));
	}

}
