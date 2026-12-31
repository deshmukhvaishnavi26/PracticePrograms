package Java2;

import java.util.HashMap;
import java.util.TreeMap;

public class SortHashMapByKeys {

	public static void main(String[] args) {
		// Sort HashMap by Keys
		
		HashMap<Integer, String> map = new HashMap<>();
		
		map.put(103, "Vaish");
		map.put(101, "Vividha");
		map.put(102, "Anish");
		
		TreeMap<Integer, String> treemap = new TreeMap<>(map);
		
		System.out.println(treemap);
		
	}

}
