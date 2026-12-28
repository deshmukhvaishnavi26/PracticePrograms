package Java2;

public class SumOfDigits {

	public static void main(String[] args) {
		// Sum of Digits of a Number
		
		int num = 12345;
		int sum = 0;
		
		while(num != 0 ) {
			int digit = num % 10;
			sum = sum + digit;
			num = num/10;
		}
		
		System.out.println("Sum of digits: " + sum);

	}

}
