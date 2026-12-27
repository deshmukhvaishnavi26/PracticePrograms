package Java2;

import java.util.ArrayList;

public class ArrayListExample {

	public static void main(String[] args) {
		// Store and Display Elements Using ArrayList
		
		ArrayList<String> employees = new ArrayList<>();
		
		// Adding 5 employees
		employees.add("Vaishnavi");
		employees.add("Rutu");
		employees.add("Abhay");
		employees.add("Priyanka");
		employees.add("Vividha");
		
		System.out.println("Employees List:");
		
		for(int i=0; i< employees.size(); i++) {
			System.out.println(employees.get(i));
		}

		//Removing one employee
		employees.remove("Vividha");
		
		System.out.println("\nUpdated Employees List:");
		
		for(int i=0; i< employees.size(); i++) {
			System.out.println(employees.get(i));
		}
		
		
	}

}
