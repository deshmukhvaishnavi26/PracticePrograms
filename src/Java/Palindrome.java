package Java;

public class Palindrome {

	public static void main(String args[]) {
		
		int num = 121;
		int original = num;
		int rev = 0;
		
		while(num != 0) {
			int last = num % 10;
			rev = rev * 10 + last;
			num = num/10;
		}
		
		if(original == rev) {
			System.out.println("It is a Palindrome number!");
		}
		else {
			System.out.println("It's not a Palindrome number!");
		}
	}
	
}
