package in.Array.Program10;

public class SumOfPrimeElements {

	public static void main(String[] args) {
		
		int[] arr = {10,15,20,25,30,35,40,45,50,2,3,5,7,11,13,17,19};
		
		int sum = 0 ;
		
		for(int x : arr)
		{
			if(isPrime(x))
			{
				sum += x ;
			}
		}
		System.out.println("The sum of prime elements :" + sum);//77
	}

	private static boolean isPrime(int x) {
		if(x <= 1) {
			return false;
		}
		for(int i = 2 ; i <= Math.sqrt(x) ; i++)
		{
			if(x % i == 0)
				return false;
		}
		
		return true;
	}

}
