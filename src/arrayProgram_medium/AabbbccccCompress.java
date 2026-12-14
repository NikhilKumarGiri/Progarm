package arrayProgram_medium;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class AabbbccccCompress {
	public static StringBuilder com(String s)
	{
		HashMap<Character,Integer> freq=new LinkedHashMap<>();
		for(char ch:s.toCharArray())
		{
			freq.put(ch, freq.getOrDefault(ch, 0)+1);
		}
		StringBuilder result=new StringBuilder();
		for(Map.Entry<Character,Integer> value:freq.entrySet())
		{
			result=result.append(value.getKey()).append(value.getValue());
		}
		
		return result;
	}

	public static void main(String[] args) {
		
System.out.println(com("naabbbcccc"));
	}

}
