package tests;

import java.util.LinkedList;

public class LinkedListTest {

	public static void main(String[] arg)
	{
		
		LinkedList<Product> link=new LinkedList();
		
		Product prodcut1=new Product("Sauce Labs Backpack", 29.99);
		Product product2=new Product("Sauce Labs Bike Light", 9.99);
	    Product product3 = new Product("Sauce Labs Onesie", 7.99);
	    Product product4 = new Product("Sauce Labs Bolt T-Shirt",  15.99);
		
		link.add(prodcut1);
		link.add(product2);
		link.set(0, product3);
		link.addFirst(product4);
		link.add(product3);
		
		System.out.println("First name is "+link.getFirst().name);
		System.out.println("First name is "+link.getLast().name);
		
		System.out.println("Size is "+link.size());
		
		  link.removeFirst();
	      link.removeLast();
		
		for(Product l: link)
		{
			System.out.println("Produc name "+l.name );
			System.out.println("Prodict price"+ l.price);
		}
		
		System.out.println("Size after removal "+link.size());
		
		
	}
	
}
