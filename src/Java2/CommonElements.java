package Java2;

public class CommonElements {

	public static void main(String[] args) {
		// Find common elements between two arrays
		
		int[] arr1 = {10, 11, 12, 13, 14};
		int[] arr2 = {10, 21, 12, 23, 14};
		
		System.out.print("Common Elements : ");

		for(int i=0; i<arr1.length; i++) {
			
			for(int j=0; j<arr2.length; j++) {
				
				if(arr1[i] == arr2[j]) {
					System.out.print(arr1[i] + " ");
					break;
				}
			}
		}
		
	}

}
