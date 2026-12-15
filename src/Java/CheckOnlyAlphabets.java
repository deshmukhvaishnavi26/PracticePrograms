package Java;

public class CheckOnlyAlphabets {

	public static void main(String[] args) {
		// Check if a String Contains Only Alphabets
		
		String str = "Selenium123";
		boolean isAlphabet = true;
		
		for(int i=0; i<str.length(); i++) {
			
			char ch = str.charAt(i);
		
			if(!((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') )){
				
				isAlphabet = false;
				break;
			}
		
		}
		
		if (isAlphabet && !str.isEmpty()) {
            System.out.println("String contains only alphabets");
        } else {
            System.out.println("String does not contain only alphabets");
        }
		
	}

}
