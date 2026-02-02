package stream_learning;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamLevel1 {
    public static void main(String[] args) {

        //1.1 basic
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int streamSum = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println(streamSum);

        //1.2
        List<String> list = Arrays.asList("a", "b", "c");
        Stream<String> stream1 = list.stream();
        Stream<String> parallelStream = list.parallelStream();

    }
}
