package Java2;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class RemoveDuplicatesUsingSet {

	public static void main(String[] args) {
		// Remove Duplicates from an Array using Set
		
		Integer[] arr1 = {11, 12, 13, 11, 13, 15};
		
		LinkedHashSet<Integer> set1 = new LinkedHashSet<>(Arrays.asList(arr1));
		
		System.out.println("Arrays with duplicates removed");
		System.out.println("Array 1: " + set1);
		
		//Without using Wrapper object
		
		int[] arr2 = {1, 2, 3, 1, 4, 5, 2};
		
		LinkedHashSet<Integer> set2 = new LinkedHashSet<>();
		
		for(int i=0; i< arr2.length; i++) {
			set2.add(arr2[i]);
		}
		
		System.out.println("Array 2: " + set2);
		
	}

}
