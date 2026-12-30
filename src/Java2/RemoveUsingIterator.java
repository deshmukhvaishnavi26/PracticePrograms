package Java2;

import java.util.ArrayList;
import java.util.Iterator;

public class RemoveUsingIterator {

	public static void main(String[] args) {
		// REmove Element using Iterator
		
		ArrayList<String> names = new ArrayList<>();
		
		names.add("Vaish");
		names.add("Vividha");
		names.add("Kittu");
		names.add("Anish");
		
		Iterator<String> itr = names.iterator();
		
		while(itr.hasNext()) {
			
			String name = itr.next();
			
			if(name.equals("Anish")) {
				
				itr.remove();
				
			}
		}

		System.out.println(names);
	}

}
