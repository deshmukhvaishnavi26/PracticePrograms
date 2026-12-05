package Java;

public class FibonacciSeries {

	public static void main(String[] args) {
		
		//In the Fibonacci series, each number is the sum of the previous two numbers.

		int first = 0;
		int second = 1;
		
		for(int i=2; i<=10; i++) {
			
			System.out.println(first + " ");
			int next = first + second;
		
			first = second;
			second = next;
		}
		
	}

}
