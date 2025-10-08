package in.Array.Program15;

public class SortArrayDesc {

	public static void main(String[] args) {

		int[] arr = { 453, 12, 324, 111, 2, 76 };

		System.out.println("Arrays Before Sorting : ");

		for (int a : arr) {
			System.out.print(a + " ");
		}
		System.out.println(" ");

		int temp = 0;

		// logic for Sorting
		System.out.println("Arrays After Sorting : ");

		for (int i = 0 ; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] < arr[j]) {

					temp = arr[j];
					arr[j] = arr[i];
					arr[i] = temp;
				}
			}
		}

		for (int a : arr) {
			System.out.print(a + " ");
		}

	}

}
