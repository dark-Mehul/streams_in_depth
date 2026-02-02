import java.util.Arrays;
import java.util.List;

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










    }
}
