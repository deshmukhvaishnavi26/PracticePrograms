package Java;

public class ReverseEachWord {

	public static void main(String[] args) {
		
		String str = "Selenium with Java";
		String word = "";
		String result = "";
		
		for(int i=0; i<str.length(); i++) {
			
			char ch = str.charAt(i);
			
			if(ch != ' ') {
				word = ch + word;
			}
			else {
				result = result + word + " ";
				word = "";
			}
		}
		
		result = result + word;
		
		System.out.println("Original String : " + str);
		System.out.println("Reverse String : " + result);

	}

}
