package com.cg.local.test.stream.intermediate;

import com.cg.local.test.vo.Person;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ComparatorExample {
    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
                new Person("John", "Doe", 30),
                new Person("Jane", "Doe", 25),
                new Person("John", "Smith", 35),
                new Person("Jane", "Doe", 30) // Same first/last name as the second, but different age
        );

        // Create a comparator that sorts by multiple fields
        Comparator<Person> multiFieldComparator = Comparator
                .comparing(Person::getFirstName) // Primary sort by firstName
                .thenComparing(Person::getLastName) // Secondary sort by lastName
                .thenComparingInt(Person::getAge); // Tertiary sort by age (using thenComparingInt for int primitive)

        // Sort the list using the chained comparator
        people.stream().sorted(multiFieldComparator)
                .forEach(p -> printPerson(p));
    }

    private static void printPerson(Person person) {
        String personDetails = person.getFirstName() + " " +
                person.getLastName() + " " + person.getAge();
        System.out.println(personDetails);
        //String fullName - return the
    }
}
