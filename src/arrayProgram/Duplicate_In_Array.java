package arrayProgram;

import java.util.HashSet;
import java.util.Set;

public class Duplicate_In_Array {
	static  void duplicateElement(int[ ] a)
	{

        // Stores all unique elements encountered so far
		Set<Integer> seen=new HashSet<>();
		// Stores duplicate elements
		Set<Integer> duplicate=new HashSet<>();
		for(int i:a)
		{
			 // add() returns false if element already exists
			if(!seen.add(i))
			{
			// Element is already present, so it is a duplicate
			duplicate.add(i);
			
			}
		}System.out.print(duplicate+" ");
		//return a;
		
	}

	public static void main(String[] args) {
		int[]a= {1,2,1,2,1,5,6};
		duplicateElement(a);
	}

}
//seen keeps track of elements already visited.
//If add() returns false, the element is already present.
//Such elements are added to the duplicate set.
//A HashSet automatically prevents duplicate entries in the duplicate list.