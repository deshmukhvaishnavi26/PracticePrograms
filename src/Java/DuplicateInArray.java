package Java;

public class DuplicateInArray {

	public static void main(String[] args) {
		//Find Duplicate element in an Array
		
		int[] arr = {11, 12, 13, 11, 14, 15};
		
		for(int i=0; i< arr.length; i++) {
			for(int j= i+1; j< arr.length; j++) {
				if(arr[i] == arr[j]) {
					System.out.println("Duplicate array: " + arr[i]);
				}
			}
		}

	}

}
