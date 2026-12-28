package Java2;

import java.util.HashSet;

public class CommonElementsUsingHashset {

	public static void main(String[] args) {
		// Find common elements between two arrays using HashSet
		
		int[] arr1 = {10, 20, 30, 40, 50};
		int[] arr2 = {30, 40, 50, 60, 70};
		
		HashSet<Integer> set = new HashSet<>();
		
		for(int i=0; i< arr1.length; i++) {
			set.add(arr1[i]);
		}
		
		//store common elements
		
		HashSet<Integer> common = new HashSet<>();
		
		for(int i=0; i<arr2.length; i++) {
			if(set.contains(arr2[i])) {
				common.add(arr2[i]);
			}
		}
		
		System.out.println("Common Elements: " + common);
  
	}

}
