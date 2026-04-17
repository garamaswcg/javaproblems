package com.cg.local.test.algorithms;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class EnumMapExample {
    // 1. Define an enum type
    public enum DayOfWeek {
        MONDAY,
        TUESDAY,
        WEDNESDAY,
        THURSDAY,
        FRIDAY,
        SATURDAY,
        SUNDAY
    }

    public static void main(String[] args) {
        // 2. Create an EnumMap, specifying the key enum type in the constructor
        EnumMap<DayOfWeek, String> activityMap = new EnumMap<>(DayOfWeek.class);

        // 3. Add key-value pairs using the put() method
        activityMap.put(DayOfWeek.MONDAY, "Soccer");
        activityMap.put(DayOfWeek.TUESDAY, "Basketball");
        activityMap.put(DayOfWeek.WEDNESDAY, "Hiking");
        activityMap.put(DayOfWeek.THURSDAY, "Karate");
        activityMap.put(DayOfWeek.FRIDAY, "English Class");

        // 4. Print the entire map (output is in the enum's natural order)
        System.out.println("Activity Map: " + activityMap);

        // 5. Access a value using the get() method
        String mondayActivity = activityMap.get(DayOfWeek.MONDAY);
        System.out.println("On Monday, I play: " + mondayActivity);

        // 6. Iterate over the EnumMap
        for (Map.Entry<DayOfWeek, String> entry : activityMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // 7. Remove an entry
        activityMap.remove(DayOfWeek.SUNDAY); // No value to remove, returns null
        activityMap.remove(DayOfWeek.FRIDAY); // Removes Friday's entry, returns "English Class"

        System.out.println("Updated Map after removal: " + activityMap);

        String key1 = new String("A");
        String key2 = new String("A"); // Different object reference than key1

        IdentityHashMap<String, Integer> map = new IdentityHashMap<>();
        map.put(key1, 1);
        map.put(key2, 2); // This will add a new entry, not overwrite the first one

        System.out.println("IdentityHashMap size " +map.size()); // Output: 2

        HashMap<String,Integer> hashMap = new HashMap<>();
        hashMap.put(key1,1);
        hashMap.put(key2,2);

        System.out.println("HashMap size " +hashMap.size()); // Output: 3

    }
}

