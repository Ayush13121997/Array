package in.Array.Program19;

public class BinarySearchRecursion {

	public static int binarySearch(int a[], int l, int h, int key) {

		int index = -1;

		int mid;

		while (l <= h) {

			mid = (l + h) / 2;

			if (a[mid] == key) {

				return mid;
			} else if (a[mid] < key) {

				return binarySearch(a, mid + 1, h, key);

			} else {

				return binarySearch(a, l, mid - 1, key);

			}

		}

		return index;
	}

}
