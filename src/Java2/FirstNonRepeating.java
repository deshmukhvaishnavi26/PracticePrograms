package Java2;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeating {

	public static void main(String[] args) {
		// Find First Non-Repeating Character Using LinkedHashMap
		
		String str = "automation";
		
		LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
		
		for(int i=0; i<str.length(); i++) {
			
			char ch = str.charAt(i);
			
			map.put(ch, map.getOrDefault(ch, 0) + 1);
			
		}
		
		for(Map.Entry<Character, Integer> entry : map.entrySet()) {
			
			if(entry.getValue() == 1) {
				
				System.out.println("First Non Repeating Element : " + entry.getKey());
				break;
				
			}
			
		}

	}

}
