package generic;

public class ObjectByReferenec {
	String s;
	//The value of i changes from 9 to 10.
	//The assignment expression itself returns the assigned value (10).
	int i=9;

	public static void main(String args[])

	{
		ObjectByReferenec obj = new ObjectByReferenec();
		System.out.println(obj.i = 10);
		System.out.println(obj.s = "ujs");
	}
}
