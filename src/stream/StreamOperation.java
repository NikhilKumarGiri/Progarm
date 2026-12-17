package stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamOperation {

	public static void main(String[] args) {
		List<Integer> arr= Arrays.asList(1,2,4,9,89,789,88,76);
		List<Integer>newlist=arr.stream().filter(a->a%2==0)
		//.filter(n->n/2==0)
		.distinct()
		//by default sort asc to desc if we customize it need to write like (a,b)->(b-a) 
		.sorted((a,b)->(b-a))
		//from start how many element 
		.limit(2)
		.collect(Collectors.toList());
		System.out.println(newlist);
	}

}
