package Java;

public class RemoveDuplicateChar {

	public static void main(String[] args) {
		// Remove duplicate character from a string
		
		String str = "Programming";
		String result = "";
		
		for(int i=0; i< str.length(); i++) {
			
			char ch = str.charAt(i);
			boolean isDuplicate = false;
			
			for(int j=0; j<i; j++) {
				
				if(ch == str.charAt(j)) {
					isDuplicate = true;
					break;
				}
			}
			
			if(!isDuplicate) {
				result = result + ch;
			}
		}
		
		System.out.println("Result : " + result);
		
	}

}
