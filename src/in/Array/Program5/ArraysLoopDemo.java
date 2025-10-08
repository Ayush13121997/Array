package in.Array.Program5;

import java.util.Scanner;

public class ArraysLoopDemo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array : ");
		int size = sc.nextInt();
		int[] arr = new int[size];
		System.out.println("Enter the " + size +" elements of array : ");

		for(int i = 0 ; i < arr.length ; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Arrays elements by using for each loop : ");
		
		for(int j=0;j< arr.length ;j++)
		{
			System.out.println("index="+j+" a["+j+"]="+arr[j]);
			
		}
		
		
		System.out.println("Arrays elements by using While loop : ");
		
		int index = 0 ;
		
		while(index < arr.length)
		{
			System.out.println("index="+index+" arr["+index+"]="+arr[index]);
			index++;
		}
		
		System.out.println("Arrays elements by using for each loop : ");
		
		for(int x : arr)
		{
			System.out.println(x + " ");
		}
		
		sc.close();

	}

}
