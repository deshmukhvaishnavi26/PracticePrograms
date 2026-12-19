package Java;

public class RemoveDuplicateFromArray {

	public static void main(String[] args) {
		
		//Remove Duplicates from an Array
		
		int[] arr = {10, 20, 10, 30, 20, 40};

        int[] unique = new int[arr.length];

        int index = 0;

        for (int i = 0; i < arr.length; i++) {

            boolean isDuplicate = false;

            for (int j = 0; j < index; j++) {

                if (arr[i] == unique[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                unique[index] = arr[i];
                index++;
            }
        }

        System.out.print("Array after removing duplicates: ");

        for (int i = 0; i < index; i++) {
            System.out.print(unique[i] + " ");
        }

	}

}
