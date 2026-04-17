package com.cg.local.test.algorithms;

import org.json.JSONArray;
import org.json.JSONObject;

public class IterateJSONArrayExample {
    public static void main(String[] args) {
        String jsonString = "[{\"name\":\"John\", \"age\":30}, {\"name\":\"Jane\", \"age\":25}]";
        JSONArray jsonArray = new JSONArray(jsonString);

        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject obj = jsonArray.getJSONObject(i); // Get the JSON object at the current index
            String name = obj.getString("name");
            int age = obj.getInt("age");

            System.out.println("Name: " + name + ", Age: " + age);
        }
    }
}
