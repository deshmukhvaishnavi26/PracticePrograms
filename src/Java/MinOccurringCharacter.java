package Java;

public class MinOccurringCharacter {

	public static void main(String[] args) {

		// Find the Minimum Occurring Character in a String

        String str = "success";

        char minChar = ' ';
        int minCount = str.length() + 1;
        
        for(int i=0; i< str.length(); i++) {
        	
        	int count = 0;
        	
        	for(int j=0; j< str.length(); j++) {
        		
        		if(str.charAt(i) == str.charAt(j)) {
        			count++;
        		}
        	}
        	
        	if(count < minCount) {
        		minCount = count;
        		minChar = str.charAt(i);
        	}
        }
        
        System.out.println("Minimum occurring character: " + minChar);
        System.out.println("Minimum occurrence: " + minCount);

	}

}
