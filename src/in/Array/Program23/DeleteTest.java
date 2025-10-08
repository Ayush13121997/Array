package in.Array.Program23;

import java.util.Arrays;

public class DeleteTest {

	public static void main(String[] args) {
		
		int a[] = {10,20,30,40,50};
		
		System.out.println(Arrays.toString(a));
		
		System.out.println(Arrays.toString(DeleteDemo.deleteAtLocation(a , 3)));
		
		System.out.println(Arrays.toString(DeleteDemo.deleteAllElements(a)));
		
		System.out.println(Arrays.toString(DeleteDemo.deleteElement(a , 20)));

	}

}
