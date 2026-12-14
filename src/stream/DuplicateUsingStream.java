package stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DuplicateUsingStream {

	public static void main(String[] args) {
		int arr[] = { 1,2, 2, 10, 2, 2, 3, 9, };

		List<Integer> l = Arrays.stream(arr).boxed().distinct().collect(Collectors.toList());
		System.out.print(l);

	}

}
