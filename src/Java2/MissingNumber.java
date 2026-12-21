package Java2;

public class MissingNumber {

	public static void main(String[] args) {
		// Find the Missing Number in an Array
		
		int[] arr = {1, 2, 3, 5, 6};
		
		int n = 6;
		int sum = 0;
		
		for(int i=0; i< arr.length; i++) {
			sum = sum + arr[i];
		}

		int expSum = n * (n+1) / 2;
		
		int missingNum = expSum - sum;
		
		System.out.println("Missing number : " + missingNum);
	}

}
