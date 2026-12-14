package generic;

public class ShortName {

	public static void main(String[] args) {
		String s="Nikhil kaumar Giri";
		
		String word[]=s.split(" ");
		for(String b:word)
		{
			//char c=Character.toUpperCase(b.charAt(0));
			String v=b.substring(0,1).toUpperCase();
			System.out.print(v+".");

			}
	}

}
