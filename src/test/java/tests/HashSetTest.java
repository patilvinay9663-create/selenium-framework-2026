package tests;

import java.util.HashSet;

public class HashSetTest {

	public static void main(String[] args) {
		
		HashSet<String> products=new HashSet();
		
		products.add("Backpack");
		products.add("Bike Light");
	    products.add("Backpack");
	    products.add("Onesie");
	    
	    System.out.println(products);
	    System.out.println(products.size());
	    System.out.println(products.add("Backpack"));
	    System.out.println(products.add("Fleece Jacket"));
	    System.out.println(products);

	}

}
