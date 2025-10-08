package in.Array.Program22;

import java.util.Arrays;

public class InsertTest {
	
	public static void main(String[] args) {
		
		int a[]= {10,20,30,40,50};
		
		System.out.println(Arrays.toString(a));
		
		System.out.println(Arrays.toString(InsertDemo.insertAtLast(a,60)));
		
		System.out.println(Arrays.toString(InsertDemo.insertAtFirst(a,5)));
		
		System.out.println(Arrays.toString(InsertDemo.insertAtGivenLocation(a,70,4)));
		
	}

}
