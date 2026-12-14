package arrayProgram_medium;

import java.util.HashSet;
import java.util.Iterator;

public class UniqueSetIterartor {
	public static void unique(int arr[])
	{
		HashSet<Integer> hs=new HashSet<>();
		for(int num:arr)
		{
			hs.add(num);
		}
		//Iterator helps us traverse or access elements stored inside HashSet one by one
		//hasNext() checks whether another element is available.
		//next() retrieves the current next element from HashSet.
		Iterator<Integer> it =hs.iterator();
		while(it.hasNext())
		{
			int n=it.next();
			if(n%2==0)
			{
				System.out.println("Even-"+n);
			}
			else
			{
				System.out.println("Odd-"+n);
			}
			
		}
		
	}

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,8,10,11};
		unique(arr);
	}

}
