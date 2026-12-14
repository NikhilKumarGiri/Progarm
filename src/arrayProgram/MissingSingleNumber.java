package arrayProgram;

public class MissingSingleNumber {
	public static void main(String[] args) {

		int arr[] = { 1, 3, 4 };

		int actualSum = 0;
		int n = 4;

		int expectedSum = n * (n + 1) / 2;

		for (int num : arr) {
			actualSum += num;
		}

		int missingNum = expectedSum - actualSum;

		System.out.println(missingNum);
	}
}