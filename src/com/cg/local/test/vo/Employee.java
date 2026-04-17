package com.cg.local.test.vo;

public class Employee {

    public Employee(String firstName, String lastName, String department, int age, int salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.age = age;
        Salary = salary;
    }

    private String firstName;

    private String lastName;

    private String department;

    private int age;

    private int Salary;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getSalary() {
        return Salary;
    }

    public void setSalary(int salary) {
        Salary = salary;
    }
}
