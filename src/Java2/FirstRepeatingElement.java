package Java2;

public class FirstRepeatingElement {

	public static void main(String[] args) {
		// find the first repeating element in an array
		
		int[] arr = {10, 20, 30, 20, 40, 10};
		
		boolean found = false;
		
		for(int i=0; i<arr.length; i++) {
			
			for(int j= i+1; j<arr.length; j++) {
				
				if(arr[i] == arr[j]) {
					System.out.println("Element Found : " + arr[i]);
					found = true;
					break;
				}
			}
			
			if(found) {
				break;
			}
		}
		
		if(!found) {
			System.out.println("Repeating Element not found!");
		}

	}

}
