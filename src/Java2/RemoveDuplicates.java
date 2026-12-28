package Java2;

import java.util.ArrayList;
import java.util.HashSet;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// Remove Duplicate Numbers Using HashSet
		
		ArrayList<Integer> numbers = new ArrayList<>();
		
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(10);
		numbers.add(40);
		numbers.add(50);
		numbers.add(20);
		
		System.out.println("Original List: " + numbers);
		
		HashSet<Integer> set = new HashSet<>(numbers);
		
		System.out.println("Unique Elements: " + set);
		
		if(numbers.size() != set.size()) {
			System.out.println("\nDuplicate elements Found!");
		}
		else {
			System.out.println("No Duplicates!");
		}

	}

}
