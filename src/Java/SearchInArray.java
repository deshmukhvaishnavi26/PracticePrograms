package Java;

public class SearchInArray {

	public static void main(String[] args) {
		// Search element in an Array
		
		int[] arr = { 11, 12, 13, 14, 15 };
		
		int search = 12;
		boolean found = false;
		
		for(int ele : arr) {
			
			if(ele == search) {
				found = true;
				System.out.println("Element found : " + ele);
				break;
			}
		}
		
		if(!found) {
			System.out.println("Element not found!");
		}

	}

}
