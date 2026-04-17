package com.cg.local.test.algorithms;

import org.json.JSONArray;
import java.util.Iterator;

public class IterateJSONArrayIteratorExample {
    public static void main(String[] args) {
        String jsonString = "[\"reading\", \"gaming\", \"coding\"]";
        JSONArray jsonArray = new JSONArray(jsonString);

        Iterator<Object> iterator = jsonArray.iterator();
        while (iterator.hasNext()) {
            Object element = iterator.next();
            System.out.println("Hobby: " + element.toString());
        }
    }
}

