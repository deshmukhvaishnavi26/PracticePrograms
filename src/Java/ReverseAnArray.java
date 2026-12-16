package Java;

public class ReverseAnArray {

	public static void main(String[] args) {
		// Reverse an Array
		
		int[] arr = {11, 12, 13, 14, 15};
		int[] rev = new int[arr.length];
		
		for(int i=0; i< arr.length; i++) {
			
			rev[i] = arr[arr.length-1 - i];
			
		}

		System.out.println("Original Array :");
		for(int ele : arr) {
			System.out.print(ele + " ");
		}
		
		System.out.println();
		
		System.out.println("Reversed Array :");
		for(int ele : rev) {
			System.out.print(ele + " ");
		}
	}

}
