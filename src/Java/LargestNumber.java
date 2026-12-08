package Java;

public class LargestNumber {

	public static void main(String[] args) {
		
		//Find the Largest of Three Numbers
		
		int num1 = 12;
		int num2 = 23;
		int num3 = 14;
		
		if(num1 > num2 && num1 > num3) {
			System.out.println(num1 + " is the largest number!");
		}
		else if(num2 > num1 && num2 > num3) {
			System.out.println(num2 + " is the largest number!");
		}
		else {
			System.out.println(num3 + " is the largest number!");
		}
	
	}

}
