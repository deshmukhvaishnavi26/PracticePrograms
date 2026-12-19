package Java;

public class AverageOfArray {

	public static void main(String[] args) {
		// Find Average of Array Element
		
		int[] arr = {11, 12, 13, 14, 15};
		
		int sum = 0;
		int avg = 0;
		
		for(int ele : arr) {
			sum = sum + ele;
		}

		avg = sum / arr.length;
		
		System.out.println("Total Sum : " + sum);
		System.out.println("Average : " + avg);
		
	}

}
