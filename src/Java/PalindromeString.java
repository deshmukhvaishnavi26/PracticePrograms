package Java;

public class PalindromeString {

	public static void main(String[] args) {
		
		String str = "aba";
		String rev = "";
		
		for(int i= str.length()-1; i>=0; i--) {
			rev = rev + str.charAt(i);
		}

		System.out.println("Original String: " + str);
		System.out.println("Reversed String: " + rev);
		
		if(str.equals(rev)) {
			System.out.println("It is a Palindrome String!");
		}
		else {
			System.out.println("Its not a Palindrome String!");
		}
	}

}
