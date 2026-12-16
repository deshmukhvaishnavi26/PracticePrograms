package Java;

public class LargestInArray {

	public static void main(String[] args) {
		// Largest element in an Array
		
		int[] arr = {10, 20, 30};
		int max = 0;
		
		for(int ele : arr) {
			
			if(ele > max) {
				max = ele;
			}
		}
		
		System.out.println("Largest element in an array : " + max);
	}

}
