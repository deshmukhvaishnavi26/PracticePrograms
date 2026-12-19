package Java;

public class OddEvenInArray {

	public static void main(String[] args) {
		// Print Odd Even elements in an Array
		
		int[] arr = { 11, 12, 13, 14, 15, 16};
		
		System.out.println("Even Elements : ");
		
		for(int ele : arr) {
			
			if(ele % 2 == 0) {
				System.out.print(ele + " ");
			}
			
		}

		System.out.println();
		
		System.out.println("Odd Elements : ");
		
		for(int ele : arr) {
			
			if(ele % 2 != 0) {
				System.out.print(ele + " ");
			}
			
		}

	}

}
