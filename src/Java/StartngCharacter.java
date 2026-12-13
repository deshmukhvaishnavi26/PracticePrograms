package Java;

public class StartngCharacter {

	public static void main(String[] args) {
		// check whether a String starts with a particular character
		
		String str = "Selenium";
		char ch = 'S';
		
		if(str.charAt(0) == ch) {
			System.out.println("String starts with " + ch);
		}
		else {
			System.out.println("String does not starts with " + ch);
		}
	}

}
