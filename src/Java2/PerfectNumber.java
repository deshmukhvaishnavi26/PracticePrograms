package Java2;

public class PerfectNumber {

	public static void main(String[] args) {
		// check whether a number is a Perfect Number
		
		int num = 16;
		int sum = 0;
		
		for(int i=1; i<num; i++) {
			
			if(num % i == 0) {
				sum = sum + i;
			}
		}
		
		if(num == sum) {
			System.out.println(num + " is a Perfect Number!");
		}
		else {
			System.out.println(num + " is not a Perfect Number!");
		}

	}

}
