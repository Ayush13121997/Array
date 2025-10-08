package in.Array.Program11;

public class SumOfFactorialOfElements {

	public static void main(String[] args) {
		
		int arr[]= {1,2,3,4,5};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			int fact=1;
			for(int j=1;j<=arr[i];j++) {
				fact=fact*j;
			}
			sum=sum+fact;
		}
		System.out.println("Sum of factorial of elements in array is: "+sum);
	}
}
