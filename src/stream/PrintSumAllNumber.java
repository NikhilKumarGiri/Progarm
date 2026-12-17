package stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class PrintSumAllNumber {

	public static void main(String[] args) {
		List<Integer> l=Arrays.asList(1,2,3,4,8);
				Optional<Integer> stream=l.stream().reduce((a,b)->(a+b));
				System.out.println( stream.get());
				
		
	}

}
