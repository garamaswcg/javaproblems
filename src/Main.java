import com.cg.local.test.vo.Employee;
import com.cg.local.test.algorithms.PrimeNoVerifier;
import com.cg.local.test.algorithms.PrimeNoVerifierImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static final String DEPT_LCI = "LCI";

    public static final String DEPT_BT = "BT";

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");
        System.out.println();
        List<Employee> employeeList = loadEmployee();
        System.out.println("Size of employeeList is " + employeeList.size());
        employeeList.stream().map(e -> e.getFirstName() + " " + e.getLastName() + " " + e.getDepartment())
                .forEach(System.out::println);
        Predicate<Employee> employeePredicate = e -> DEPT_LCI.equalsIgnoreCase(e.getDepartment());
        List<Employee> empLciList = employeeList.stream()
                .filter(employeePredicate)
                .map(e -> changeEmpDept(e)).toList();
        System.out.println();
        System.out.println("Size of empLciList is " + empLciList.size());
        empLciList.stream().map(e -> e.getFirstName() + " " + e.getLastName() + " " + e.getDepartment())
                .forEach(System.out::println);
        employeeList.addAll(empLciList);
        System.out.println();
        System.out.println("New Size of employeeList is " + employeeList.size());
        employeeList.stream().map(e -> e.getFirstName() + " " + e.getLastName() + " " + e.getDepartment())
                .forEach(System.out::println);
        System.out.println();
        System.out.println("Checking for Prime Number");
        PrimeNoVerifier primeNoVerifier = new PrimeNoVerifierImpl();
        boolean isPrimeNo = false;
        int no = 331;
        try {
            isPrimeNo = primeNoVerifier.isNoPrime(no);
        } catch (Exception e) {
            System.out.println("Exception faced is " + e.getMessage());
        }
        System.out.println("Prime Number verification for " + no + " is " + isPrimeNo);
    }

    private static List<Employee> loadEmployee() {
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(getEmployee("Kumar", "Sanjit", "BT", 29, 50000));
        employeeList.add(getEmployee("Rizwana", "Shaikh", "BT", 25, 50000));
        employeeList.add(getEmployee("Bhagwat", "Sanket", "LCI", 25, 50000));
        employeeList.add(getEmployee("Gangadhar", "Mishra", "LCI", 25, 50000));
        employeeList.add(getEmployee("Praapti", "Laad", "LCI", 25, 50000));
        employeeList.add(getEmployee("Ganesh", "R", "LCI", 49, 50000));
        return employeeList;
    }

    private static Employee getEmployee(String firstName, String lastName,
                                        String department, int age, int salary) {
        Employee employee = new Employee(firstName, lastName, department, age, salary);
        return employee;
    }

    private static Employee changeEmpDept(Employee employee) {
        Employee e = new Employee(employee.getFirstName(),
                employee.getLastName(), DEPT_BT,
                employee.getAge(), employee.getSalary());
        return e;
    }
}