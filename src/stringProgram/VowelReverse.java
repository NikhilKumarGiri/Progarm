package stringProgram;

public class VowelReverse {
	public static char[] reverseVowel(String s)
	
	{
		char arr[]=s.toCharArray();
		int left=0;
		int right=arr.length-1;
		while(left<right)
		{
			//if not vowel next left if found left and right vowel then swap
			//+"" to convert a char into a String.conatins String ()
			while(left<right && !"AEIOUaeiou".contains(arr[left]+""))
			{
				left++;
			}
		
		while(left<right && !"AEIOUaeiou".contains(arr[right]+""))
		{
			right--;
		}
		char temp=arr[left];
		arr[left]=arr[right];
		arr[right]=temp;
		left++;
		right--;
		
		
		}return arr;
		
	}

	public static void main(String[] args) {
		String s="tohikup";
		System.out.println(reverseVowel(s));
	}

}
