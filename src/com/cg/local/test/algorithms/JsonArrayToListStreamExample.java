package com.cg.local.test.algorithms;

import org.json.JSONArray;
import java.util.List;
import java.util.stream.Collectors;

public class JsonArrayToListStreamExample {
    public static void main(String[] args) {
        String jsonStringArray = "[\"Alex\", \"Dan\", \"Rex\", \"Tony\"]";
        JSONArray jsonArray = new JSONArray(jsonStringArray);

        // Convert JSONArray to List<Object>, then stream and map to List<String>
        List<String> resultList = jsonArray.toList().stream()
                .filter(String.class::isInstance) // Ensure all elements are strings
                .map(String.class::cast)
                .collect(Collectors.toList());

        System.out.println(resultList);
    }
}

