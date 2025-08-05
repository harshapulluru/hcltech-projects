package com.example;
import java.util.HashMap;
import java.util.Map;
public class MapClass {

	public static void main(String[] args) {
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 90);
        scores.put("Bob", 85);
        scores.put("Charlie", 92);
        System.out.println("Alice's score: " + scores.get("Alice"));
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        if (scores.containsKey("Bob")) {
            System.out.println("Bob's score is available.");
        }
        scores.remove("Charlie");
    }

	

}
