package stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamDeclare {

	public static void main(String[] args) {
		//list to stream
		List<Integer> ls=Arrays.asList(1,2,8,3,4,4,45,9);
		Stream<Integer>s=ls.stream();
		
		//int array to stream
		int arr[]= {1,3,2,8,9};
		IntStream stream=Arrays.stream(arr);
		
		//
		Stream<Integer> intstream=Stream.of(1,2,3,4,8);
		
		//-> help to create next element start from 0 and limit 100
		Stream.iterate(0, a->a+1).limit(100);
	}

}
