package Java;

public class ReverseWordOrder {

	public static void main(String[] args) {
		// Reverse the order of words
		
		String str = "Selenium with Java";
		String word = "";
		String result = "";
		
		for(int i = str.length()-1; i>=0; i--) {
			
			char ch = str.charAt(i);
			
			if(ch != ' ') {
				word = ch + word;
			}
			else {
				result = result + word + " ";
				word = "";
			}
		}
		
		result = result  + word;

		System.out.println("Original String : " + str);
		System.out.println("Reversed String : " + result);
	}

}
