package tests;

import java.util.HashMap;

public class HashMapPractice {

    public static void main(String[] args) {

        HashMap<String, String> credentials = new HashMap<>();

        credentials.put("standard_user", "secret_sauce");
        credentials.put("problem_user", "secret_sauce");
        credentials.put("visual_user", "secret_sauce");

        System.out.println(credentials);
        System.out.println("Total users: " + credentials.size());
        credentials.put("performance_glitch_user", "secret_sauce");
        System.out.println("User names are "+ credentials.keySet());
        System.out.println(credentials.containsKey("problem_user"));
        System.out.println(credentials.get("visual_user"));
        
    }
}
