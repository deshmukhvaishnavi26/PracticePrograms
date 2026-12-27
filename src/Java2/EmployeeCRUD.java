package Java2;

import java.util.ArrayList;

public class EmployeeCRUD {

	public static void main(String[] args) {
		// Create an ArrayList of employee names.
		// - Add five employee names.
		// - Retrieve the third employee.
		// - Update one employee name.
		// - Remove one employee.
		// - Check whether a particular employee exists.
		// - Print the final list and its size.
		
		ArrayList<String> names = new ArrayList<>();
		
		// - Add five employee names.
		names.add("Vaishnavi");
		names.add("Priyanka");
		names.add("Rutu");
		names.add("Geeta");
		names.add("Abhay");
		
		// - Retrieve the third employee.
		System.out.println("Third Employee: " + names.get(2));
		
		// - Update one employee name.
		names.set(3, "Geetanjali");
		
		// - Remove one employee.
		names.remove(4);
		
		// - Check whether a particular employee exists.
		System.out.println("Is Geetanjali Present? " + names.contains("Geetanjali"));
		
		// - Print the final list and its size.
		System.out.println("Final List : " + names);
		System.out.println("Size : " + names.size());
	}

}
