package stringProgram;

public class WordCountSpacesTab {
	public static int countWord(String s)
	{
		if(s.trim().isEmpty() ||s==null)
		{
			return 0;
		}
		//trim remove space from beginning and ending
		//\\s space + more than 1 space  
		String []arr=s.trim().split("\\s+");
		return arr.length;
	}

	public static void main(String[] args) {
		System.out.println(countWord("  "));
	}

}
