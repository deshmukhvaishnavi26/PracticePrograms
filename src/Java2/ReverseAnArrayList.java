package Java2;

import java.util.ArrayList;

public class ReverseAnArrayList {

	public static void main(String[] args) {
		// Add Elements in Reverse Order into Another ArrayList
		
		ArrayList<Integer> numbers = new ArrayList<>();
		
		numbers.add(10);
		numbers.add(11);
		numbers.add(12);
		numbers.add(13);
		numbers.add(14);
		numbers.add(15);
		
		ArrayList<Integer> reverse = new ArrayList<>();
		
		for(int i= numbers.size()-1; i>=0; i--) {
			reverse.add(numbers.get(i));
		}

		System.out.println("Original : " + numbers);
		System.out.println("Reversed : " + reverse);
		
	}

}
