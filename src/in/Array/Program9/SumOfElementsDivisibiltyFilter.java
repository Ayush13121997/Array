package in.Array.Program9;

public class SumOfElementsDivisibiltyFilter {
	
	public static void main(String[] args) {
		
		int[] arr = {10,15,20,25,30,35,40,45,50};
		
		int sum = 0 ;
		
		for(int x : arr)
		{
			if(x % 2 == 0 && x % 3 == 0)
			{
				sum += x ;
			}
		}
		System.out.println("The sum of elements divisible by 2 and 3 :" + sum);
		
	}

}
