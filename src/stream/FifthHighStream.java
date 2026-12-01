package stream;

import java.util.Arrays;

public class FifthHighStream {
	
	public static int fifthHigh(int[] arr) {
		int fifthHighest = Arrays.stream(arr)          // Convert array to IntStream
                .distinct()           // Remove duplicate elements
                .boxed()             // Convert int to Integer objects
                .sorted((a, b) -> b - a) // Sort in descending order
                .skip(4)             // Skip first 4 highest elements
                .findFirst()         // Get the next element (5th highest)
                .get();              // Extract value from Optional<Integer>
			
		return fifthHighest;
	}

	public static void main(String[] args) {
		int a[]= {1,2,2,3,6,4,12,9,24};
		System.out.println(fifthHigh(a));
	}

	

}
