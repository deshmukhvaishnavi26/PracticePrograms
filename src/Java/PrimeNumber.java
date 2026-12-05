package Java;

public class PrimeNumber {

	public static void main(String args[]) {
	
		int num = 7;
		int count = 0;
		
		if (num <= 1) {
			System.out.println("Its not a prime number");
		}
		
		else {
			
			for(int i=2; i<=num; i++) {
				if( num % i == 0 ) {
					count++;
				}
				
				if( count >= 2 ) {
					System.out.println("Its not a prime number");
					break;
				}
				
			}
			
			if(count == 1) {
				System.out.println("Its a prime number!");
			}
			
		}
		
	}
	
}
