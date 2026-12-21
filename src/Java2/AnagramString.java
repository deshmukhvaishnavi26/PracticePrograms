package Java2;

import java.util.Arrays;

public class AnagramString {

	public static void main(String[] args) {
		// Check whether two Strings are Anagrams
		
		String str1 = "listen";
		String str2 = "Silent";
		
		str1 = str1.toLowerCase();
		str2 = str2.toLowerCase();
		
		if(str1.length() != str2.length()) {
			System.out.println("The strings are not Anagrams!");
		}
		else {
			char[] arr1 = str1.toCharArray();
			char[] arr2 = str2.toCharArray();
			
			Arrays.sort(arr1);
			Arrays.sort(arr2);
			
			if(Arrays.equals(arr1, arr2)) {
				System.out.println("The Strings are Anagrams");
			}
			else {
				System.out.println("The strings are not Anagrams!");
			}
		}
			

	}

}
