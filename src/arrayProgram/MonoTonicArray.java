package arrayProgram;
//Array should be in ascending or decreasing order
public class MonoTonicArray {
	static boolean checkMonotonic(int []a){
		// Assume array is increasing
		boolean increase=true;
		boolean decrease=true;
		for(int i=0;i<a.length-1;i++)
		{
			// If current element is smaller than next,
            // array cannot be decreasing
			if(a[i]<a[i+1])
			{
				decrease=false;
			}
			else
			{
				increase=false;
			}
		}
		 // If either increasing OR decreasing is true
		if(decrease || increase)
		{
			return true;

		}
		return false;
		
	}
	public static void main(String[] args) {
		int []a= {1,2,67,3,7,8};
		System.out.println(checkMonotonic(a));
	}

}
