package arrayProgram_medium;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FifthHighest {
	static int fifth(int a[])
	{
		Set<Integer> s=new HashSet<>();
		for(int b:a)
		{
			s.add(b);
		}
		Integer []arr=s.toArray(new Integer[0] );
		Arrays.sort(arr);
		return arr[arr.length-5];
		
	}

	public static void main(String[] args) {
		int a[]= {1,2,2,3,6,4,12,9,24};
		System.out.println(fifth(a));

	}

}
