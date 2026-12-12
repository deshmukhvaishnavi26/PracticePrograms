package Java;

public class DuplicateCharacter {

	public static void main(String[] args) {
		// Find duplicate character in a string

	        String str = "programming";

	        for (int i = 0; i < str.length(); i++) {

	            boolean isDuplicate = false;

	            // Check whether this character appeared earlier
	            for (int k = 0; k < i; k++) {
	                if (str.charAt(i) == str.charAt(k)) {
	                    isDuplicate = true;
	                    break;
	                }
	            }

	            if (isDuplicate) {
	                continue;
	            }

	            // Check whether this character appears again
	            for (int j = i + 1; j < str.length(); j++) {

	                if (str.charAt(i) == str.charAt(j)) {
	                    System.out.println("Duplicate character: " + str.charAt(i));
	                    break;
	                }
	            }
	        }
	    }

}
