package stringProgram;

public class ReverseOnlyRequiredString {
	static void reverse(String s,String desiredword)
	{
		String words[]=s.split(" ");
		for(String word:words)
		{
			if(word.equals(desiredword))
			{
				//because you're using the object only once.
				System.out.print(new StringBuilder(word).reverse()+" ");
			}
			else
			{
				System.out.print(word+" ");
			}
		}
	
	}

	public static void main(String[] args) {
		reverse("i am a ggood boy", "boy");

	}

}/*append()
reverse()
delete()
replace()
insert()
toString()
length()
charAt() */ //we can use this instead of replace
