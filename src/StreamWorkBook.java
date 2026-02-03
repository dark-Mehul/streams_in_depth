import streams_demo.Employee2;

import java.util.*;
import java.util.stream.Collectors;

public class StreamWorkBook {

    public static void main(String[] args) {
//        ### Exercise 1: Basic Filtering
//        **Problem**: Given a list of integers, filter out all odd numbers.

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> oddNumbers = numbers.stream().filter(it -> it%2!=0).toList();
        System.out.println(oddNumbers);

        /*
        ### Exercise 2: Transformation
*       *Problem**: Convert all strings to uppercase.
         */
        List<String> names = Arrays.asList("alice", "bob", "charlie", "david");
        List<String> upperCaseName = names.stream().map(String::toUpperCase).toList();
        System.out.println(upperCaseName);

        /*
        Exercise 3: Aggregation
*       *Problem**: Find the sum of all numbers.
         */
        List<Integer> numbers3 = Arrays.asList(1, 2, 3, 4, 5);
        int sum_of_numbers3 = numbers3.stream().mapToInt(Integer::intValue).sum();
        int sum_using_reduce = numbers.stream()
                .reduce(0, Integer::sum);
        System.out.println(sum_of_numbers3);
        System.out.println(sum_using_reduce);

        /*
        Exercise 4: Counting
*       *Problem**: Count how many strings start with 'A'.
         */
        List<String> words = Arrays.asList("Apple", "Banana", "Avocado", "Cherry", "Apricot");
        long count_with_a = words.stream().filter(str->str.startsWith("A")).count();
        System.out.println(count_with_a);

        /*
        Exercise 5: Removing Duplicates
        **Problem**: Remove duplicate elements from the list.
         */
        List<Integer> numbers5 = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5);

        List<Integer> distinct_number_5 = numbers5.stream().distinct().toList();
        System.out.println(distinct_number_5);

        /*
        Exercise 6: Sorting
        **Problem**: Sort strings by length in descending order.
         */
        List<String> words6 = Arrays.asList("apple", "pie", "banana", "strawberry");
        List<String> sorted_on_length = words6.stream().sorted(Comparator.comparing(String::length).reversed()).toList();
        System.out.println(sorted_on_length);


        /*
        Exercise 7: Limiting Results
        **Problem**: Get the first 3 even numbers.
         */

        List<Integer> numbers7 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> first_3_even = numbers7.stream().filter(e->e%2==0).limit(3).toList();
        System.out.println(first_3_even);


        /*
        Exercise 8: Matching
        **Problem**: Check if all numbers are positive.
         */
        List<Integer> numbers8 = Arrays.asList(1, -2, 3, 4, 5);
        boolean allPositive = numbers8.stream().allMatch(e-> e>0);
        System.out.println(allPositive);


        /*
        Exercise 9: Finding Maximum
        **Problem**: Find the longest string.
         */
        List<String> words9 = Arrays.asList("cat", "elephant", "dog", "butterfly");
        Optional<String> longest_length_word = words9.stream().max(Comparator.comparing(String::length));
        System.out.println(longest_length_word);


        /*
        Exercise 10: Joining
        **Problem**: Join all strings with a comma separator.
         */
        List<String> words10 = Arrays.asList("Java", "Python", "JavaScript", "C++");
        String join_words = words10.stream().collect(Collectors.joining(", "));
        System.out.println(join_words);


        /*
         Exercise 11: Complex Filtering
        **Problem**: From a list of employees, get names of those in IT department with salary > 50000.
         */

        List<Employee2> employees = Arrays.asList(
                new Employee2("Alice", "IT", 60000),
                new Employee2("Bob", "HR", 45000),
                new Employee2("Charlie", "IT", 55000),
                new Employee2("David", "IT", 48000)
        );

        List<String> empl = employees.stream().filter(emp->emp.getDepartment().equalsIgnoreCase("IT") && emp.getSalary()>50000).map(Employee2::getName).toList();
        System.out.println(empl);


        /*
        Exercise 12: Grouping
        **Problem**: Group employees by department.
         */

        Map<String,List<Employee2>> dept_empl_map = employees.stream().collect(Collectors.groupingBy(Employee2::getDepartment));
        System.out.println(dept_empl_map);

        Map<String,List<String>> dept_empl_map2 = employees.stream().collect(Collectors.groupingBy(Employee2::getDepartment,Collectors.mapping(Employee2::getName,Collectors.toList())));
        System.out.println(dept_empl_map2);








    }
}
