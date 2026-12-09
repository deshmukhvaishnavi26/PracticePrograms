package Java;

public class CountCharacter {

	public static void main(String[] args) {

		String str = "Apple";
		char search = 'p';
		int count = 0;
		
		for(int i=0; i < str.length(); i++) {
			if(str.charAt(i) == search) {
				count++;
			}
		}
		
		System.out.println("Character : " + search);
		System.out.println("Occurance : " + count);

	}

}
