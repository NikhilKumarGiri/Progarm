package stringProgram;

import java.util.Arrays;

public class SecondLargestSorting {
	static int secondLarge(int []arr)
	{
		Arrays.sort(arr);
		//last element highest arr[] value
		int largest=arr[arr.length-1];
		//starting from 2nd element because 1st is largest
		for(int i=arr.length-2;i>0;i--)
		{
			if(arr[i]!=largest)
			{
				return arr[i];
			}
		}return -1;
		
	}
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,2,3,4,7,7,9,57};
		System.out.println(secondLarge(arr));
	}

}
