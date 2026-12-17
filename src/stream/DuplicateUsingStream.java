package stream;

import java.util.Arrays;
import java.util.HashSet;

public class DuplicateUsingStream {

	public static void main(String[] args) {
		int arr[] = { 1,2, 2, 10, 2, 2, 3, 9, 9};
		HashSet<Integer> hs=new HashSet<>();
		//convert the array into stream
		//Checks whether the number already exists in the HashSet
		//Removes repeated values
		//Converts the result into an array
		int dup[]=Arrays.stream(arr)
				.filter(n->!hs.add(n))
				.distinct()
				.toArray();
		System.out.println(Arrays.toString(dup));

	}

}
