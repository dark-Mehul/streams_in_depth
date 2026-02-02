package streams_demo;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    static List<Employee> employees = Arrays.asList(
            new Employee(1, "Abraham", 29, "IT", "Mumbai", 20000, "Male"),
            new Employee(2, "Mary", 27, "Sales", "Chennai", 25000, "Female"),
            new Employee(3, "Joe", 28, "IT", "Chennai", 22000, "Male"),
            new Employee(4, "John", 29, "Sales", "Gurgaon", 29000, "Male"),
            new Employee(5, "Liza", 25, "Sales", "Bangalore", 32000, "Female"),
            new Employee(6, "Peter", 27, "Admin", "Mumbai", 31500, "Male"),
            new Employee(7, "Harry", 30, "Research", "Kochi", 21000, "Male")
    );
    public static void main(String[] args) {
        //Question -. find the list of employee whose name is going to start with 'A'
        List<Employee> employeeList_starting_with_A = employeeList_starting_with_A = employees.stream().filter(e->e.getName().startsWith("A")).toList();
        System.out.println(employeeList_starting_with_A);

        //question 2 -> group the employees by department name
        Map<String,List<Employee>> employeeList_by_department_name = employees.stream().collect(Collectors.groupingBy(Employee::getDepartNames));
        System.out.println(employeeList_by_department_name);

        //question 3 -> find the total count of employees.
        long size = employees.stream().count();
        System.out.println(size);

        //question 4 -> find the maximum age of employee
        int max_age_employee = employees.stream().max(Comparator.comparing(Employee::getAge)).get().getAge();
        System.out.println(max_age_employee);

        //question 5-> find all the dept
        List<String> dept_names = employees.stream().map(Employee::getDepartNames).toList();
        System.out.println(dept_names);

        //question 6 -> fine the count of employees in each department
        Map<String,Long> dept_head_count =  employees.stream().collect(Collectors.groupingBy(Employee::getDepartNames,Collectors.counting()));
        System.out.println(dept_head_count);

        //question 7 -> find the age of employees whose age is less than 30
        List<Employee> employee_under_26 = employees.stream().filter(e->e.getAge()<30).toList();
        System.out.println(employee_under_26);
        Map<String,Integer> name_to_age_map = employees.stream().filter(e->e.getAge()<30).collect(Collectors.toMap(Employee::getName,Employee::getAge));
        System.out.println(name_to_age_map);


        //question 8 -> find the list of employees whose age is between 26 and 31
        Map<String,Integer> employee_under_26_31 = employees.stream().filter(e->e.getAge()<31 && e.getAge()>26).collect(Collectors.toMap(Employee::getName,Employee::getAge));
        System.out.println(employee_under_26_31);

        //question 9-> find the average age of male and female employee
        Map<String,Double> avg_age_male_female = employees.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.averagingInt(Employee::getAge)));
        System.out.println(avg_age_male_female);


        //question 10 -> find the dept who is having max number of employees
        String max_headCount_dept = String.valueOf(employees.stream().collect(Collectors.groupingBy
                (Employee::getDepartNames,Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).get());

        System.out.println(max_headCount_dept);

        //question 11-> Find the Employee who stays in Mumbai and sort them by their names
        List<Employee> employees_with_city = employees.stream().filter(e-> e.getAddress().equalsIgnoreCase("Mumbai")).sorted(Comparator.comparing(Employee::getName)).toList();

        //question 12 -> Find the average salary in all departments
        Map<String,Double> avg_salary_by_dept = employees.stream().collect(Collectors.groupingBy(Employee::getDepartNames,Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(avg_salary_by_dept);
    }
}
