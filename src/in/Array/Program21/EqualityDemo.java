package in.Array.Program21;

public class EqualityDemo {

	public static boolean equals(int[] a, int[] b) {
		// TODO Auto-generated method stub

		for (int i = 0; i < a.length; i++) {

			if (a[i] != b[i]) {

				return false;
			}

		}

		return true;
	}

}
