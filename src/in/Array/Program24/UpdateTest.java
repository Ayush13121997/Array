package in.Array.Program24;

import java.util.Arrays;

public class UpdateTest {

	public static void main(String[] args) {
		
		int a[] = {10,20,25,40,50};
		
		System.out.println(Arrays.toString(a));
		
		System.out.println(Arrays.toString(UpdateDemo.updateElementAtLocation(a , 2 ,30)));
		
		System.out.println(Arrays.toString(UpdateDemo.updateBasedOnElement(a , 25 ,30)));
	}

}
