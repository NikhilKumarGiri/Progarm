package stream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamIterartor {

	public static void main(String[] args) {
		List<Integer>list=Stream.iterate(0, x->x+1)
		//limit to 100
		.limit(100)
		//skip the 1st element 0
		.skip(1)
		.collect(Collectors.toList());
		System.out.println(list);
	}

}
