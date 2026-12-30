package Java2;

import java.util.HashSet;

public class DuplicateElements {

	public static void main(String[] args) {
		// Find Duplicate Elements Using HashSet
		
		int[] arr = {10, 20, 30, 10, 40, 20, 50};
		
		HashSet<Integer> set = new HashSet<>();
		HashSet<Integer> duplicates = new HashSet<>();
		
		for(int i=0; i<arr.length; i++) {
			
			if(!set.add(arr[i])) {
				duplicates.add(arr[i]);
			}
			
		}
		
		System.out.println("Duplicate Elements: " + duplicates);

	}

}
