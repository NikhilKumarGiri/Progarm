package arrayProgram_medium;

import java.util.HashSet;

public class UniqueEvenOdd {
	static void uniqueEvenOdd(int arr[])
	{	
		HashSet<Integer>unique=new HashSet<>();
		for(int num:arr)
		{
			if(unique.add(num))
			{
				if(num%2==0)
				{
				System.out.println("even--"+num);
				}
				else
				{
					System.out.println("odd--"+num);
				}
			}
			
		}
		
	}

	public static void main(String[] args) {
		int[] arr = {10, 15, 22, 33, 40,10,43};
		uniqueEvenOdd(arr);
		
	}

}
