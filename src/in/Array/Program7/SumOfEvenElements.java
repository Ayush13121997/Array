package in.Array.Program7;

public class SumOfEvenElements {

	public static void main(String[] args) {
		
		int[] arr = {10,15,20,25,30,35};
		
		int sum = 0 ;
		
		for(int x : arr)
		{
			if(x % 2 == 0)
			{
				sum += x ;
			}
		}
		System.out.println("The sum of even elements :" + sum);//60
		
	}

}
