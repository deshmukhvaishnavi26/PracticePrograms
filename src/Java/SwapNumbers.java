package Java;

public class SwapNumbers {

	public static void main(String[] args) {
		// Swap Two Numbers

		int a = 10;
		int b = 20;
		int temp = 0;
		
		System.out.println("Before Swap : ");
		System.out.println("a : " + a);
		System.out.println("b : " + b);
		
		temp = a;
		a = b;
		b = temp;
		
		System.out.println("After Swap : ");
		System.out.println("a : " + a);
		System.out.println("b : " + b);
		
	}

}
