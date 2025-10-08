package in.Array.Program21;

import java.util.Arrays;

public class EqualityTest {

	public static void main(String[] args) {
		
		System.out.println(EqualityDemo.equals(new int[] {10,20,30} , new int[] {10,20,30}));
		
		System.out.println(EqualityDemo.equals(new int[] {10,20,30} , new int[] {10,40,30}));
		
		System.out.println(EqualityDemo.equals(new int[] {10,20,30} , new int[] {20,10,30}));
		
		int a[] = {10,20,30};
		
		int b[] = {30,10,20};
		
		Arrays.sort(a);
		
		Arrays.sort(b);
		
		System.out.println(EqualityDemo.equals(a, b));

	}

}
