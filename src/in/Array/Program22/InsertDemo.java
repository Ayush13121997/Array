package in.Array.Program22;

public class InsertDemo {

	public static int[] insertAtLast(int[] a, int value) {
		
		int i,b[]= new int[a.length+1];
		
		for(i = 0 ; i< a.length;i++)
		{
			b[i] = a[i];
		}
		b[i]= value;
		
		return b;
	}

	public static int[] insertAtFirst(int[] a, int value) {
		
		int i,b[]= new int[a.length+1];
		
		b[0]= value;
		
		for(i = 0 ; i< a.length;i++)
		{
			b[i+1] = a[i];
		}
		
		
		return b;
	}

	public static int[] insertAtGivenLocation(int[] a, int value , int location) {
		
		int i,k=0,b[]= new int[a.length+1];
		
		for(i = 0 ; i< location;i++)
		{
			b[k++] = a[i];
		}
		b[k++]= value;
		for(i = location ; i < a.length;i++)
		{
			b[k++] = a[i];
		}
		
		return b;
	}

}
