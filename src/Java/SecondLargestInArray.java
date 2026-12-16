package Java;

public class SecondLargestInArray {

	public static void main(String[] args) {
		// Find Second Largest in an Array
		
		int[] arr = {10, 11, 12, 13, 15, 14};
		int secondLarge = 0;
		int largest = 0;
		
		for(int ele : arr) {
			
			if(ele > largest) {
				secondLarge = largest;
				largest = ele;
			}
			else if(ele> secondLarge && ele != largest) {
				secondLarge = ele;
			}
		}
		
		System.out.println("Largest : " + largest);
		System.out.println("Second Largest : " + secondLarge);
	}

}
