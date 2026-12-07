package Java;

public class Armstrong {

	public static void main(String args[]) {
		
		//Check whether a number is an Armstrong number
		
		int num = 153;
		int original = num;
		int n = num;

		int count = 0;
		int total = 0;
		
		 // Count the number of digits
        while (n != 0) {
            n = n / 10;
            count++;
        }
        
        while(num != 0) {
        	
        	int last= num%10;
        	
        	int power = 1;
        	
        	for(int i=1; i<=count; i++) {
        		power = power*last;
        	}
        	
        	total = total + power;
        	
        	num= num/10;
        }
        
        if(original== total) {
        	System.out.println(original + " is an Armstromg Number");
        }
        else {
        	System.out.println(original + " is not an Armstromg Number");
        }
        
		
		
		
	}
	
}
