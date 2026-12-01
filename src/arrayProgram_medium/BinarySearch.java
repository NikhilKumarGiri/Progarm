package arrayProgram_medium;

public class BinarySearch {
	static int search(int []a,int target)
	{
		int left =0;
		int right=a.length-1;
		 // Continue until start crosses end
		while(left<=right)
		{
			 // Find middle index
            // This formula prevents integer overflow
			int mid=right-left/2;
			 // If target is found, return its index
			if(a[mid]==target)
			{
				return mid;
			}
			// If target is greater than middle element,
            // search in the right half
			else if(a[mid]<target)
			{
				left++;
			}
			// If target is smaller than middle element,
            // search in the left half
			else 
			{
				right--;
			}
			// Target not found
		}return -1;
	
	}

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,9,12,15,16,17};
		int target=1;
		int result=search(a,target);
		// Check the result
		if(result!=-1)
		{
			System.out.println("target index is "+result);
		}
		else
		{
			System.out.println("Not found");
		}
	}

}
