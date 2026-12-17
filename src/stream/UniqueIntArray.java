package stream;

import java.util.Arrays;

public class UniqueIntArray {
	public static String unique(int[] arr) {
		int unique[] = Arrays.stream(arr).distinct().toArray();
		return Arrays.toString(unique);
	}

	public static void main(String[] args) {
		int arr[] = {1, 2, 3, 4, 8, 6, 9, 2, 1, 3};
		System.out.println(unique(arr));
	}

}
