package in.Array.Program6;

import java.util.Scanner;

public class SumOfElements {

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
		int sum =0;
		for(int j =0;j< arr.length ;j++)
		{
			sum += arr[j] ;
			
		}
		System.out.println("The sum using for loop:" + sum);
		
		sum = 0 ;
		for(int x : arr)
		{
			sum += x ;
		}
		System.out.println("The sum using for-each loop:" + sum);
	}

}
