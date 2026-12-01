package integer;

public class AmstrongNumber {
	static void amstrong(int num)
	{
		 //int num = 153;
	        int originalNum = num;
	        int sum = 0;

	        while (num > 0) {
	            int digit = num % 10;
	            sum = sum + (digit * digit * digit);
	            num = num / 10;
	        }
		
		if(sum==originalNum) {
			System.out.println("Armstrong");
		}
		else {
			System.out.println("Not Armstrong");
		}
		}

	public static void main(String[] args) {
		amstrong(153);
	}

}
