package Java;

public class CountWords {

	public static void main(String[] args) {
		// Count words in a string
		
		String str = "Selenium with Java";
		int count = 0;
		
		for(int i=0; i< str.length(); i++) {
			
			if( str.charAt(i) != ' ' && 
				(i==0 || str.charAt(i-1) == ' ')) {
				
				count++;
			}
		}

		System.out.println("Total number of words: " + count);
	}

}
