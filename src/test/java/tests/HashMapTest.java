package tests;

import java.util.HashMap;
import java.util.Map;

public class HashMapTest {

	public static void main(String[] args) {

		HashMap<String, String> users= new HashMap<>();
		
		users.put("standard_user", "secret_sauce");
		users.put("problem_user", "secret_sauce");
	    users.put("performance_glitch_user", "secret_sauce");
	    
	    System.out.println(users);
	    System.out.println("Size is "+users.size());
	    
	    
	    System.out.println(users.get("standard_user"));
	    System.out.println(users.get("problem_user"));
	    System.out.println(users.get("locked_out_user"));
	    users.put("standard_user", "new_password");
	    System.out.println(users);
	    System.out.println("Size: " + users.size());
	    
	    
	    users.putIfAbsent("standard_user", "another_password");

	    users.putIfAbsent("new_user", "test123");
	    
	    System.out.println(users);
	    System.out.println(users.containsKey("standard_user"));
	    System.out.println(users.containsValue("test123"));
	    System.out.println(users.containsKey("admin"));
	    System.out.println(users.remove("problem_user"));
	    System.out.println(users);
	    users.remove("standard_user", "new_password");

	    System.out.println(users);
	    System.out.println("Size: " + users.size());
	    System.out.println(users.keySet());
	    System.out.println(users.values());
	    System.out.println(users.entrySet());
	    for (Map.Entry<String, String> entry : users.entrySet()) {
	        System.out.println("Username: " + entry.getKey());
	        System.out.println("Password: " + entry.getValue());
	        System.out.println(users.getOrDefault("standard_user", "Not Found"));

	        System.out.println(users.getOrDefault("unknown_user", "Not Found"));
	        users.replace("standard_user", "updated_password");

	        System.out.println(users);
	        users.replace("standard_user", "updated_password", "secret123");

	        System.out.println(users);
	        users.clear();

	        System.out.println(users);
	        System.out.println(users.size());
	        System.out.println(users.isEmpty());
	    }
	}

}
