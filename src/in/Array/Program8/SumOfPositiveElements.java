package in.Array.Program8;

public class SumOfPositiveElements {

	public static void main(String[] args) {
		
		int[] arr = {10,-15,20,-25,30,35,-40};
		
		int sum = 0 ;
		
		for(int x : arr)
		{
			if(x > 0)
			{
				sum += x ;
			}
		}
		System.out.println("The sum of positive elements :" + sum);//95
	}

}
