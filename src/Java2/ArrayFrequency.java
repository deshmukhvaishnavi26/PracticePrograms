package Java2;

import java.util.HashMap;
import java.util.Map;

public class ArrayFrequency {

	public static void main(String[] args) {
		
		// Count Frequency of Every Element in an Integer Array Using HashMap
		
		int[] arr = {10, 20, 10, 30, 20, 10};
		
		HashMap<Integer, Integer> map = new HashMap<>();
		
		for(int i=0; i<arr.length; i++) {
			
			map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
			
		}
		
		for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
			
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}
		

	}

}
