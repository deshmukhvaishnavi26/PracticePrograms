package Java;

public class SwapNumbersWithoutTemp {

	public static void main(String[] args) {
		
		// Swap Two Numbers Without Temporary Variable

		int a = 10;
		int b = 20;
		
		System.out.println("Before Swap :");
		System.out.println("a : " + a);
		System.out.println("b : " + b);
		
		a = a+b;
		b = a-b;
		a = a-b;
		
		System.out.println("After Swap :");
		System.out.println("a : " + a);
		System.out.println("b : " + b);
		
		
	}

}
