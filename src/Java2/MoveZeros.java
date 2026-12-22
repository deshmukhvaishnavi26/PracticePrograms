package Java2;

public class MoveZeros {

	public static void main(String[] args) {
		// Move all zeros to the end of an array
		
		int[] arr = {10, 0,20, 0, 30, 0, 40};
		int index = 0;
		
		for(int i=0; i<arr.length; i++) {
			
			if(arr[i] != 0) {
				arr[index] = arr[i];
				index++;
			}
		}
		
		while(index < arr.length) {
			arr[index] = 0;
			index++;
		}
		
		System.out.println("Array after moving zeros: ");
		
		for(int i=0; i<arr.length; i++) {
			System.out.print(arr[i] + " ");
		}

	}

}
