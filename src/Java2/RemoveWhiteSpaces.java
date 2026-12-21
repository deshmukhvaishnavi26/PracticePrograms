package Java2;

public class RemoveWhiteSpaces {

	public static void main(String[] args) {
		// Remove all white spaces from a String
		
		String str = "Java With Selenium";
		
		String result = str.replaceAll("\\s", "");
		
		System.out.println("Original String : " + str);
		System.out.println("String without Spaces : " + result);
		
		//Without ReplaceAll()
		
		String str2 = "Java With Selenium";
		String res = "";
		
		for(int i=0; i< str2.length(); i++) {
			
			char ch = str.charAt(i);
			
			if(ch != ' ') {
				res = res + ch;
			}
		}
		
		System.out.println("String without Spaces : " + res);

	}

}
