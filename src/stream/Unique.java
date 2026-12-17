package stream;

import java.util.Arrays;

public class Unique {

	public static void main(String[] args) {
		int arr[]= {1,2,3,33,2,3,1,8};
		int[] result=Arrays.stream(arr).distinct().toArray();
		System.out.println(Arrays.toString(result));
	}

}
