# Java Streams: From Scratch to SDE-2/SDE-3 Mastery

## Table of Contents
1. [Foundation Level (Beginner)](#foundation-level)
2. [Intermediate Level](#intermediate-level)
3. [Advanced Level (SDE-2)](#advanced-level)
4. [Expert Level (SDE-2/SDE-3)](#expert-level)
5. [Interview-Specific Topics](#interview-topics)
6. [Common Pitfalls & Best Practices](#pitfalls)
7. [Practice Problems by Level](#practice-problems)

---

## Foundation Level (Beginner)

### 1.1 What are Streams?
**Concept**: Streams are a sequence of elements that support sequential and parallel aggregate operations. They're NOT data structures but a view of data.

**Key Understanding**:
- Streams don't store data
- Streams are functional in nature (don't modify source)
- Streams are lazy (computation happens only when needed)
- Streams can be consumed only once

**First Code Example**:
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

// Traditional approach
int sum = 0;
for (int num : numbers) {
    sum += num;
}

// Stream approach
int streamSum = numbers.stream()
                      .mapToInt(Integer::intValue)
                      .sum();
```

### 1.2 Creating Streams

**From Collections**:
```java
List<String> list = Arrays.asList("a", "b", "c");
Stream<String> stream1 = list.stream();
Stream<String> parallelStream = list.parallelStream();
```

**From Arrays**:
```java
String[] array = {"a", "b", "c"};
Stream<String> stream2 = Arrays.stream(array);
Stream<String> stream3 = Stream.of("a", "b", "c");
```

**From Values**:
```java
Stream<Integer> stream4 = Stream.of(1, 2, 3);
Stream<String> stream5 = Stream.empty();
```

**Infinite Streams**:
```java
// Generate infinite stream
Stream<Double> randoms = Stream.generate(Math::random);

// Iterate infinite stream
Stream<Integer> evenNumbers = Stream.iterate(0, n -> n + 2);

// Limited infinite stream
Stream<Integer> first10Evens = Stream.iterate(0, n -> n + 2).limit(10);
```

**From Files**:
```java
Stream<String> lines = Files.lines(Paths.get("file.txt"));
```

### 1.3 Stream Pipeline Components

**Three Parts**:
1. **Source**: Where stream comes from
2. **Intermediate Operations**: Transform the stream (lazy)
3. **Terminal Operations**: Produce result or side-effect (eager)

```java
List<String> result = list.stream()           // Source
                         .filter(s -> s.startsWith("a"))  // Intermediate
                         .map(String::toUpperCase)        // Intermediate
                         .collect(Collectors.toList());   // Terminal
```

### 1.4 Basic Intermediate Operations

**filter()**: Select elements based on predicate
```java
List<Integer> evenNumbers = numbers.stream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());
```

**map()**: Transform each element
```java
List<String> upperCase = names.stream()
    .map(String::toUpperCase)
    .collect(Collectors.toList());
```

**distinct()**: Remove duplicates
```java
List<Integer> unique = numbers.stream()
    .distinct()
    .collect(Collectors.toList());
```

**sorted()**: Sort elements
```java
List<String> sorted = names.stream()
    .sorted()
    .collect(Collectors.toList());

// Custom comparator
List<String> sortedByLength = names.stream()
    .sorted(Comparator.comparing(String::length))
    .collect(Collectors.toList());
```

**limit() and skip()**:
```java
List<Integer> first5 = numbers.stream()
    .limit(5)
    .collect(Collectors.toList());

List<Integer> skipFirst3 = numbers.stream()
    .skip(3)
    .collect(Collectors.toList());
```

### 1.5 Basic Terminal Operations

**collect()**: Gather results
```java
List<String> list = stream.collect(Collectors.toList());
Set<String> set = stream.collect(Collectors.toSet());
```

**forEach()**: Perform action on each element
```java
numbers.stream().forEach(System.out::println);
```

**count()**: Count elements
```java
long count = numbers.stream().filter(n -> n > 5).count();
```

**findFirst() and findAny()**:
```java
Optional<Integer> first = numbers.stream().findFirst();
Optional<Integer> any = numbers.stream().findAny();
```

**anyMatch(), allMatch(), noneMatch()**:
```java
boolean hasEven = numbers.stream().anyMatch(n -> n % 2 == 0);
boolean allPositive = numbers.stream().allMatch(n -> n > 0);
boolean noNegative = numbers.stream().noneMatch(n -> n < 0);
```

---

## Intermediate Level

### 2.1 Advanced Intermediate Operations

**flatMap()**: Flatten nested structures
```java
List<List<String>> nestedList = Arrays.asList(
    Arrays.asList("a", "b"),
    Arrays.asList("c", "d")
);

List<String> flattened = nestedList.stream()
    .flatMap(Collection::stream)
    .collect(Collectors.toList());
// Result: [a, b, c, d]
```

**Real-world flatMap example**:
```java
class Order {
    List<Item> items;
}

// Get all items from all orders
List<Item> allItems = orders.stream()
    .flatMap(order -> order.getItems().stream())
    .collect(Collectors.toList());
```

**peek()**: Intermediate operation for debugging
```java
List<String> result = names.stream()
    .filter(s -> s.startsWith("A"))
    .peek(s -> System.out.println("Filtered: " + s))
    .map(String::toUpperCase)
    .peek(s -> System.out.println("Mapped: " + s))
    .collect(Collectors.toList());
```

### 2.2 Specialized Streams

**IntStream, LongStream, DoubleStream**:
```java
// Avoid boxing/unboxing overhead
IntStream intStream = IntStream.range(1, 10);  // 1 to 9
IntStream intStreamClosed = IntStream.rangeClosed(1, 10);  // 1 to 10

int sum = IntStream.range(1, 101).sum();
double average = IntStream.range(1, 101).average().getAsDouble();
int max = IntStream.range(1, 101).max().getAsInt();
```

**Converting between Stream types**:
```java
// Stream<Integer> to IntStream
IntStream intStream = numbers.stream().mapToInt(Integer::intValue);

// IntStream to Stream<Integer>
Stream<Integer> boxed = IntStream.range(1, 10).boxed();
```

### 2.3 Reduction Operations

**reduce()**: Combine elements into a single result
```java
// Sum using reduce
int sum = numbers.stream()
    .reduce(0, (a, b) -> a + b);

// Or using method reference
int sum2 = numbers.stream()
    .reduce(0, Integer::sum);

// Product
int product = numbers.stream()
    .reduce(1, (a, b) -> a * b);

// Find max
Optional<Integer> max = numbers.stream()
    .reduce(Integer::max);
```

**Three forms of reduce**:
```java
// 1. With identity value (returns T)
T reduce(T identity, BinaryOperator<T> accumulator)

// 2. Without identity (returns Optional<T>)
Optional<T> reduce(BinaryOperator<T> accumulator)

// 3. With combiner for parallel streams
<U> U reduce(U identity, 
             BiFunction<U, ? super T, U> accumulator,
             BinaryOperator<U> combiner)
```

### 2.4 Collectors Deep Dive

**toList(), toSet(), toCollection()**:
```java
List<String> list = stream.collect(Collectors.toList());
Set<String> set = stream.collect(Collectors.toSet());
TreeSet<String> treeSet = stream.collect(Collectors.toCollection(TreeSet::new));
```

**joining()**:
```java
String joined = names.stream()
    .collect(Collectors.joining());  // "AliceBobCharlie"

String joinedWithDelimiter = names.stream()
    .collect(Collectors.joining(", "));  // "Alice, Bob, Charlie"

String joinedWithPrefixSuffix = names.stream()
    .collect(Collectors.joining(", ", "[", "]"));  // "[Alice, Bob, Charlie]"
```

**counting(), summingInt(), averagingInt()**:
```java
Long count = employees.stream()
    .collect(Collectors.counting());

Integer totalSalary = employees.stream()
    .collect(Collectors.summingInt(Employee::getSalary));

Double avgSalary = employees.stream()
    .collect(Collectors.averagingInt(Employee::getSalary));
```

**groupingBy()**: Group elements by a classifier
```java
// Group employees by department
Map<String, List<Employee>> byDept = employees.stream()
    .collect(Collectors.groupingBy(Employee::getDepartment));

// Count employees per department
Map<String, Long> countByDept = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.counting()
    ));

// Average salary per department
Map<String, Double> avgSalaryByDept = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.averagingDouble(Employee::getSalary)
    ));
```

**partitioningBy()**: Split into two groups (true/false)
```java
Map<Boolean, List<Integer>> partitioned = numbers.stream()
    .collect(Collectors.partitioningBy(n -> n % 2 == 0));
// {false=[1,3,5], true=[2,4,6]}
```

**toMap()**:
```java
Map<Integer, Employee> employeeById = employees.stream()
    .collect(Collectors.toMap(
        Employee::getId,
        Function.identity()
    ));

// Handle duplicate keys
Map<String, String> map = employees.stream()
    .collect(Collectors.toMap(
        Employee::getDepartment,
        Employee::getName,
        (existing, replacement) -> existing  // Keep first
    ));
```

---

## Advanced Level (SDE-2)

### 3.1 Method References

**Four types of method references**:

**1. Static method reference**:
```java
// Lambda
stream.map(s -> Integer.parseInt(s))
// Method reference
stream.map(Integer::parseInt)
```

**2. Instance method reference on particular object**:
```java
String prefix = "Hello ";
// Lambda
stream.map(s -> prefix.concat(s))
// Method reference
stream.map(prefix::concat)
```

**3. Instance method reference on arbitrary object**:
```java
// Lambda
stream.map(s -> s.toUpperCase())
// Method reference
stream.map(String::toUpperCase)
```

**4. Constructor reference**:
```java
// Lambda
stream.map(s -> new Employee(s))
// Method reference
stream.map(Employee::new)
```

### 3.2 Optional Deep Dive

**Creating Optionals**:
```java
Optional<String> optional = Optional.of("value");
Optional<String> nullable = Optional.ofNullable(getValue());
Optional<String> empty = Optional.empty();
```

**Consuming Optionals**:
```java
// Old way (avoid)
if (optional.isPresent()) {
    String value = optional.get();
}

// Better ways
optional.ifPresent(value -> System.out.println(value));

String result = optional.orElse("default");
String result2 = optional.orElseGet(() -> computeDefault());
String result3 = optional.orElseThrow(() -> new RuntimeException());
```

**Transforming Optionals**:
```java
Optional<Integer> length = optional.map(String::length);

Optional<String> upper = optional
    .filter(s -> s.length() > 5)
    .map(String::toUpperCase);
```

**flatMap with Optional** (avoid nested Optionals):
```java
Optional<String> result = optional
    .flatMap(s -> findRelated(s));  // findRelated returns Optional<String>
```

### 3.3 Advanced Collectors

**Downstream collectors**:
```java
// Group by department, then count
Map<String, Long> result = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.counting()
    ));

// Group by department, get names as comma-separated
Map<String, String> result2 = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.mapping(
            Employee::getName,
            Collectors.joining(", ")
        )
    ));

// Multi-level grouping
Map<String, Map<String, List<Employee>>> result3 = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.groupingBy(Employee::getLevel)
    ));
```

**collectingAndThen()**: Apply transformation after collecting
```java
List<String> unmodifiableList = stream
    .collect(Collectors.collectingAndThen(
        Collectors.toList(),
        Collections::unmodifiableList
    ));
```

**Custom Collector**:
```java
Collector<Employee, ?, Map<String, Employee>> toMapCollector = 
    Collector.of(
        HashMap::new,                           // Supplier
        (map, emp) -> map.put(emp.getId(), emp), // Accumulator
        (map1, map2) -> {                       // Combiner
            map1.putAll(map2);
            return map1;
        },
        Collector.Characteristics.IDENTITY_FINISH
    );
```

### 3.4 Parallel Streams

**When to use parallel streams**:
- Large datasets (>10,000 elements typically)
- CPU-intensive operations
- Operations are stateless and independent
- No shared mutable state

**Creating parallel streams**:
```java
List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
Stream<Integer> parallel1 = list.parallelStream();
Stream<Integer> parallel2 = list.stream().parallel();
```

**Critical considerations**:
```java
// WRONG - not thread-safe
List<Integer> result = new ArrayList<>();
numbers.parallelStream()
    .filter(n -> n % 2 == 0)
    .forEach(result::add);  // Race condition!

// RIGHT
List<Integer> result = numbers.parallelStream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());
```

**Controlling parallelism**:
```java
// Use ForkJoinPool with custom parallelism
ForkJoinPool customPool = new ForkJoinPool(4);
customPool.submit(() -> 
    list.parallelStream()
        .map(this::expensiveOperation)
        .collect(Collectors.toList())
).get();
```

**When NOT to use parallel streams**:
- Small datasets (overhead > benefit)
- Operations involve I/O
- Operations modify shared state
- Order matters (sorting, limiting)
- Stateful operations (distinct, sorted)

### 3.5 Stream Performance Considerations

**Lazy evaluation**:
```java
// Nothing is executed here
Stream<String> stream = list.stream()
    .filter(s -> {
        System.out.println("Filtering: " + s);
        return s.startsWith("A");
    })
    .map(s -> {
        System.out.println("Mapping: " + s);
        return s.toUpperCase();
    });

// Execution happens only when terminal operation is called
List<String> result = stream.collect(Collectors.toList());
```

**Short-circuiting operations**:
```java
// Stops as soon as first element is found
Optional<Integer> first = numbers.stream()
    .filter(n -> n > 100)
    .findFirst();  // Short-circuits

// These also short-circuit: findAny(), anyMatch(), allMatch(), noneMatch(), limit()
```

**Stateful vs Stateless operations**:
```java
// Stateless (preferred) - each element processed independently
stream.filter(s -> s.length() > 5)
      .map(String::toUpperCase)

// Stateful (use carefully) - requires tracking all elements
stream.distinct()      // Needs to remember all seen elements
      .sorted()        // Needs to see all elements before sorting
      .limit(10)       // Needs to count
```

---

## Expert Level (SDE-2/SDE-3)

### 4.1 Complex Stream Patterns

**Pattern 1: Finding top N elements**:
```java
List<Employee> top5Earners = employees.stream()
    .sorted(Comparator.comparing(Employee::getSalary).reversed())
    .limit(5)
    .collect(Collectors.toList());
```

**Pattern 2: Partitioning and processing differently**:
```java
Map<Boolean, List<Transaction>> partitioned = transactions.stream()
    .collect(Collectors.partitioningBy(t -> t.getAmount() > 1000));

List<Transaction> large = partitioned.get(true);
List<Transaction> small = partitioned.get(false);
```

**Pattern 3: Nested grouping with filtering**:
```java
Map<String, Map<String, Double>> result = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.groupingBy(
            Employee::getLevel,
            Collectors.averagingDouble(Employee::getSalary)
        )
    ));
```

**Pattern 4: Conditional accumulation**:
```java
Map<String, Integer> departmentBudget = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.summingInt(emp -> 
            emp.getLevel().equals("Senior") ? emp.getSalary() * 2 : emp.getSalary()
        )
    ));
```

**Pattern 5: Multiple aggregations on same stream**:
```java
// Calculate multiple statistics in one pass
class Stats {
    long count;
    int sum;
    double average;
    int max;
    int min;
}

Stats stats = numbers.stream()
    .collect(Collector.of(
        Stats::new,
        (s, n) -> {
            s.count++;
            s.sum += n;
            s.max = Math.max(s.max, n);
            s.min = s.count == 1 ? n : Math.min(s.min, n);
        },
        (s1, s2) -> {
            Stats merged = new Stats();
            merged.count = s1.count + s2.count;
            merged.sum = s1.sum + s2.sum;
            merged.max = Math.max(s1.max, s2.max);
            merged.min = Math.min(s1.min, s2.min);
            return merged;
        },
        s -> {
            s.average = (double) s.sum / s.count;
            return s;
        }
    ));
```

### 4.2 Stream API Limitations and Workarounds

**Cannot access index directly**:
```java
// Workaround 1: Use traditional loop
for (int i = 0; i < list.size(); i++) {
    process(list.get(i), i);
}

// Workaround 2: Use IntStream
IntStream.range(0, list.size())
    .forEach(i -> process(list.get(i), i));

// Workaround 3: Custom wrapper
class Indexed<T> {
    final int index;
    final T value;
}

List<Indexed<String>> indexed = IntStream.range(0, list.size())
    .mapToObj(i -> new Indexed<>(i, list.get(i)))
    .collect(Collectors.toList());
```

**Cannot break/return from lambda**:
```java
// Use takeWhile (Java 9+)
List<Integer> result = numbers.stream()
    .takeWhile(n -> n < 100)
    .collect(Collectors.toList());

// Or use short-circuiting
Optional<Integer> first = numbers.stream()
    .filter(n -> n > 100)
    .findFirst();
```

**Cannot handle checked exceptions**:
```java
// Wrapper method
public static <T, R> Function<T, R> wrap(CheckedFunction<T, R> func) {
    return t -> {
        try {
            return func.apply(t);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    };
}

// Usage
list.stream()
    .map(wrap(this::methodThatThrowsCheckedException))
    .collect(Collectors.toList());
```

### 4.3 Memory and Performance Deep Dive

**Understanding boxing overhead**:
```java
// BAD - boxing/unboxing overhead
Stream<Integer> stream = Stream.of(1, 2, 3, 4, 5);
int sum = stream.mapToInt(Integer::intValue).sum();

// GOOD - use primitive streams
IntStream stream = IntStream.of(1, 2, 3, 4, 5);
int sum = stream.sum();
```

**Comparing performance**:
```java
// For loop - fastest for simple operations
int sum = 0;
for (int i = 0; i < numbers.size(); i++) {
    sum += numbers.get(i);
}

// Enhanced for loop - slightly slower
int sum = 0;
for (Integer n : numbers) {
    sum += n;
}

// Sequential stream - slower due to overhead
int sum = numbers.stream()
    .mapToInt(Integer::intValue)
    .sum();

// Parallel stream - fastest for large datasets with CPU-intensive ops
int sum = numbers.parallelStream()
    .mapToInt(Integer::intValue)
    .sum();
```

**Memory considerations**:
```java
// BAD - creates intermediate collections
List<String> result = list.stream()
    .filter(s -> s.length() > 5)
    .collect(Collectors.toList())  // Creates list
    .stream()
    .map(String::toUpperCase)
    .collect(Collectors.toList());  // Creates another list

// GOOD - single stream pipeline
List<String> result = list.stream()
    .filter(s -> s.length() > 5)
    .map(String::toUpperCase)
    .collect(Collectors.toList());
```

### 4.4 Advanced Parallel Processing

**Understanding ForkJoinPool**:
```java
// Default: Runtime.getRuntime().availableProcessors()
System.setProperty("java.util.concurrent.ForkJoinPool.common.parallelism", "8");

// Custom pool
ForkJoinPool customPool = new ForkJoinPool(4);
try {
    customPool.submit(() ->
        data.parallelStream()
            .map(this::process)
            .collect(Collectors.toList())
    ).get();
} catch (Exception e) {
    e.printStackTrace();
}
```

**When parallelization hurts**:
```java
// BAD - overhead > benefit
List<Integer> small = Arrays.asList(1, 2, 3, 4, 5);
int sum = small.parallelStream()  // Overhead not worth it
    .mapToInt(Integer::intValue)
    .sum();

// BAD - synchronization kills performance
List<String> result = Collections.synchronizedList(new ArrayList<>());
data.parallelStream()
    .forEach(item -> result.add(process(item)));  // Bottleneck!

// GOOD
List<String> result = data.parallelStream()
    .map(this::process)
    .collect(Collectors.toList());  // Thread-safe collector
```

### 4.5 Stream Debugging Techniques

**Debugging with peek()**:
```java
List<String> result = list.stream()
    .peek(s -> System.out.println("Original: " + s))
    .filter(s -> s.length() > 5)
    .peek(s -> System.out.println("After filter: " + s))
    .map(String::toUpperCase)
    .peek(s -> System.out.println("After map: " + s))
    .collect(Collectors.toList());
```

**Tracking execution order**:
```java
Stream.of("a", "b", "c", "d", "e")
    .peek(s -> System.out.println("1. Original: " + s))
    .filter(s -> {
        System.out.println("2. Filter: " + s);
        return s.length() > 0;
    })
    .map(s -> {
        System.out.println("3. Map: " + s);
        return s.toUpperCase();
    })
    .forEach(s -> System.out.println("4. ForEach: " + s));
```

**Understanding lazy evaluation**:
```java
Stream<String> stream = list.stream()
    .filter(s -> {
        System.out.println("Filtering: " + s);
        return s.startsWith("A");
    });

System.out.println("Stream created, but nothing printed yet");

// Only now does filtering actually happen
stream.collect(Collectors.toList());
```

---

## Interview-Specific Topics

### 5.1 Common Interview Questions

**Q1: Explain the difference between map() and flatMap()**
```java
// map: One-to-one transformation
List<String> words = Arrays.asList("Hello", "World");
List<Integer> lengths = words.stream()
    .map(String::length)
    .collect(Collectors.toList());
// Result: [5, 5]

// flatMap: One-to-many transformation, then flattening
List<String[]> arrays = Arrays.asList(
    new String[]{"a", "b"},
    new String[]{"c", "d"}
);

List<String> flattened = arrays.stream()
    .flatMap(Arrays::stream)
    .collect(Collectors.toList());
// Result: [a, b, c, d]

// Real-world: Get all characters from all words
List<String> chars = words.stream()
    .flatMap(word -> Arrays.stream(word.split("")))
    .collect(Collectors.toList());
```

**Q2: Find duplicate elements**
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 3, 5);

// Approach 1: Using Set
Set<Integer> seen = new HashSet<>();
Set<Integer> duplicates = numbers.stream()
    .filter(n -> !seen.add(n))
    .collect(Collectors.toSet());

// Approach 2: Using groupingBy
Set<Integer> duplicates2 = numbers.stream()
    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
    .entrySet().stream()
    .filter(entry -> entry.getValue() > 1)
    .map(Map.Entry::getKey)
    .collect(Collectors.toSet());

// Approach 3: Using frequency
Set<Integer> duplicates3 = numbers.stream()
    .filter(n -> Collections.frequency(numbers, n) > 1)
    .collect(Collectors.toSet());
```

**Q3: Second highest salary**
```java
Optional<Integer> secondHighest = salaries.stream()
    .distinct()
    .sorted(Comparator.reverseOrder())
    .skip(1)
    .findFirst();
```

**Q4: Frequency of each element**
```java
Map<String, Long> frequency = words.stream()
    .collect(Collectors.groupingBy(
        Function.identity(),
        Collectors.counting()
    ));
```

**Q5: Partition list by condition**
```java
Map<Boolean, List<Integer>> partitioned = numbers.stream()
    .collect(Collectors.partitioningBy(n -> n % 2 == 0));

List<Integer> evens = partitioned.get(true);
List<Integer> odds = partitioned.get(false);
```

**Q6: Join strings with custom delimiter**
```java
String result = words.stream()
    .collect(Collectors.joining(", ", "[", "]"));
// Result: "[word1, word2, word3]"
```

**Q7: Get employees with maximum salary in each department**
```java
Map<String, Optional<Employee>> maxSalaryByDept = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.maxBy(Comparator.comparing(Employee::getSalary))
    ));

// Better: Remove Optional wrapper
Map<String, Employee> maxSalaryByDept2 = employees.stream()
    .collect(Collectors.toMap(
        Employee::getDepartment,
        Function.identity(),
        BinaryOperator.maxBy(Comparator.comparing(Employee::getSalary))
    ));
```

**Q8: Find common elements between two lists**
```java
List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
List<Integer> list2 = Arrays.asList(4, 5, 6, 7, 8);

List<Integer> common = list1.stream()
    .filter(list2::contains)
    .collect(Collectors.toList());
// Or using Set for better performance
Set<Integer> set2 = new HashSet<>(list2);
List<Integer> common2 = list1.stream()
    .filter(set2::contains)
    .collect(Collectors.toList());
```

**Q9: Reverse each word in a sentence**
```java
String sentence = "Hello World Java";
String result = Arrays.stream(sentence.split(" "))
    .map(word -> new StringBuilder(word).reverse().toString())
    .collect(Collectors.joining(" "));
// Result: "olleH dlroW avaJ"
```

**Q10: Sum of squares of all distinct even numbers**
```java
int sumOfSquares = numbers.stream()
    .filter(n -> n % 2 == 0)
    .distinct()
    .map(n -> n * n)
    .mapToInt(Integer::intValue)
    .sum();
```

### 5.2 Design Pattern Questions

**Pattern: Builder pattern with streams**
```java
Person person = Person.builder()
    .name("John")
    .age(30)
    .hobbies(Stream.of("reading", "coding")
        .collect(Collectors.toList()))
    .build();
```

**Pattern: Strategy pattern with streams**
```java
interface FilterStrategy {
    boolean test(Employee emp);
}

List<Employee> filterEmployees(List<Employee> employees, 
                               FilterStrategy strategy) {
    return employees.stream()
        .filter(strategy::test)
        .collect(Collectors.toList());
}

// Usage
filterEmployees(employees, emp -> emp.getSalary() > 50000);
```

### 5.3 Optimization Questions

**Q: Optimize this code**
```java
// BAD
List<String> result = new ArrayList<>();
for (Employee emp : employees) {
    if (emp.getSalary() > 50000) {
        String dept = emp.getDepartment();
        if (dept != null && dept.equals("IT")) {
            String name = emp.getName().toUpperCase();
            if (name.startsWith("J")) {
                result.add(name);
            }
        }
    }
}

// GOOD
List<String> result = employees.stream()
    .filter(emp -> emp.getSalary() > 50000)
    .filter(emp -> "IT".equals(emp.getDepartment()))
    .map(Employee::getName)
    .map(String::toUpperCase)
    .filter(name -> name.startsWith("J"))
    .collect(Collectors.toList());
```

---

## Common Pitfalls & Best Practices

### 6.1 Pitfalls to Avoid

**1. Reusing streams**:
```java
// WRONG
Stream<String> stream = list.stream();
stream.forEach(System.out::println);
stream.count();  // IllegalStateException: stream has already been operated upon

// RIGHT
list.stream().forEach(System.out::println);
long count = list.stream().count();
```

**2. Modifying source while streaming**:
```java
// WRONG
List<String> list = new ArrayList<>(Arrays.asList("a", "b", "c"));
list.stream()
    .forEach(s -> {
        if (s.equals("b")) {
            list.remove(s);  // ConcurrentModificationException
        }
    });

// RIGHT
List<String> toRemove = list.stream()
    .filter(s -> s.equals("b"))
    .collect(Collectors.toList());
list.removeAll(toRemove);
```

**3. Side effects in stateless operations**:
```java
// WRONG - unpredictable with parallel streams
List<String> results = new ArrayList<>();
stream.filter(s -> s.startsWith("a"))
      .forEach(results::add);  // Race condition with parallel streams

// RIGHT
List<String> results = stream
    .filter(s -> s.startsWith("a"))
    .collect(Collectors.toList());
```

**4. Unnecessary boxing**:
```java
// WRONG
int sum = Stream.of(1, 2, 3, 4, 5)
    .reduce(0, Integer::sum);  // Boxing overhead

// RIGHT
int sum = IntStream.of(1, 2, 3, 4, 5).sum();
```

**5. Not handling null properly**:
```java
// WRONG - NullPointerException risk
list.stream()
    .map(String::toUpperCase)  // Fails if list contains null
    .collect(Collectors.toList());

// RIGHT
list.stream()
    .filter(Objects::nonNull)
    .map(String::toUpperCase)
    .collect(Collectors.toList());
```

### 6.2 Best Practices

**1. Prefer method references**:
```java
// Less readable
employees.stream().map(e -> e.getName())
// More readable
employees.stream().map(Employee::getName)
```

**2. Use primitive streams when appropriate**:
```java
// Use IntStream, LongStream, DoubleStream for primitives
IntStream.range(0, 100).sum();
```

**3. Keep pipelines readable**:
```java
// WRONG - too long
employees.stream().filter(e -> e.getDept().equals("IT")).filter(e -> e.getSalary() > 50000).map(Employee::getName).sorted().collect(Collectors.toList());

// RIGHT - formatted
List<String> names = employees.stream()
    .filter(e -> "IT".equals(e.getDepartment()))
    .filter(e -> e.getSalary() > 50000)
    .map(Employee::getName)
    .sorted()
    .collect(Collectors.toList());
```

**4. Extract complex lambdas to methods**:
```java
// WRONG
list.stream()
    .filter(emp -> emp.getSalary() > 50000 && 
                   emp.getDepartment().equals("IT") &&
                   emp.getYearsOfExperience() > 5)
    .collect(Collectors.toList());

// RIGHT
list.stream()
    .filter(this::isSeniorITEmployee)
    .collect(Collectors.toList());

private boolean isSeniorITEmployee(Employee emp) {
    return emp.getSalary() > 50000 &&
           "IT".equals(emp.getDepartment()) &&
           emp.getYearsOfExperience() > 5;
}
```

**5. Close streams from I/O resources**:
```java
// Use try-with-resources
try (Stream<String> lines = Files.lines(Paths.get("file.txt"))) {
    lines.filter(line -> line.contains("error"))
         .forEach(System.out::println);
}
```

---

## Practice Problems by Level

### Level 1: Foundation
1. Filter even numbers from a list
2. Convert list of strings to uppercase
3. Find sum of all numbers
4. Count elements matching a condition
5. Remove duplicates from list
6. Sort list in reverse order
7. Get first 5 elements
8. Check if any element matches condition
9. Find maximum value
10. Join strings with comma

### Level 2: Intermediate
1. Group employees by department
2. Find average salary per department
3. Get top 3 highest salaries
4. Flatten list of lists
5. Partition numbers into even and odd
6. Convert list to map
7. Find all elements starting with 'A'
8. Count frequency of each word
9. Get names of employees in IT dept with salary > 50k
10. Find second highest salary

### Level 3: Advanced
1. Multi-level grouping (dept -> level -> count)
2. Find employees with max salary in each dept
3. Complex filtering and mapping chain
4. Custom collector implementation
5. Parallel stream performance comparison
6. Handle nested optionals with flatMap
7. Implement peek-based debugging
8. Find common elements in multiple lists
9. Calculate multiple statistics in one pass
10. Optimize given imperative code to streams

### Level 4: Expert
1. Implement custom collector for specific use case
2. Design thread-safe parallel stream processing
3. Create reusable stream pipeline components
4. Optimize memory usage in large stream operations
5. Handle checked exceptions in stream pipeline
6. Implement pagination with streams
7. Create lazy-evaluated infinite stream with memoization
8. Design stream-based ETL pipeline
9. Implement complex business logic with streams
10. Performance tune parallel vs sequential streams

---

## Real-World Scenarios

### Scenario 1: E-commerce Order Processing
```java
class Order {
    String customerId;
    List<Item> items;
    LocalDate orderDate;
    double totalAmount;
}

// Find top 10 customers by total purchase amount this month
Map<String, Double> top10Customers = orders.stream()
    .filter(order -> order.getOrderDate().getMonth() == LocalDate.now().getMonth())
    .collect(Collectors.groupingBy(
        Order::getCustomerId,
        Collectors.summingDouble(Order::getTotalAmount)
    ))
    .entrySet().stream()
    .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
    .limit(10)
    .collect(Collectors.toMap(
        Map.Entry::getKey,
        Map.Entry::getValue,
        (e1, e2) -> e1,
        LinkedHashMap::new
    ));
```

### Scenario 2: Log Analysis
```java
// Parse logs and find top 10 error sources
Map<String, Long> topErrors = Files.lines(Paths.get("app.log"))
    .filter(line -> line.contains("ERROR"))
    .map(line -> line.split("\\s+")[2])  // Extract source
    .collect(Collectors.groupingBy(
        Function.identity(),
        Collectors.counting()
    ))
    .entrySet().stream()
    .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
    .limit(10)
    .collect(Collectors.toMap(
        Map.Entry::getKey,
        Map.Entry::getValue,
        (e1, e2) -> e1,
        LinkedHashMap::new
    ));
```

### Scenario 3: Data Transformation Pipeline
```java
// Transform CSV data to structured objects
List<Employee> employees = Files.lines(Paths.get("employees.csv"))
    .skip(1)  // Skip header
    .map(line -> line.split(","))
    .filter(parts -> parts.length == 4)
    .map(parts -> new Employee(
        parts[0],
        parts[1],
        Integer.parseInt(parts[2]),
        Double.parseDouble(parts[3])
    ))
    .collect(Collectors.toList());
```

---

## Summary Cheat Sheet

### When to Use What

**filter()**: Select elements based on condition
**map()**: Transform each element
**flatMap()**: Transform and flatten nested structures
**reduce()**: Combine elements into single result
**collect()**: Gather results into collection
**groupingBy()**: Group elements by classifier
**partitioningBy()**: Split into two groups (true/false)
**sorted()**: Order elements
**distinct()**: Remove duplicates
**limit()/skip()**: Take/skip N elements
**peek()**: Debug or perform side effects
**anyMatch/allMatch/noneMatch()**: Test conditions

### Performance Tips
1. Use primitive streams (IntStream, etc.) for numbers
2. Prefer sequential for small datasets
3. Use parallel for large, CPU-intensive operations
4. Avoid stateful operations when possible
5. Keep pipelines readable
6. Extract complex logic to methods
7. Use short-circuiting operations
8. Don't create unnecessary intermediate collections

### Interview Preparation Checklist
- [ ] Understand lazy evaluation
- [ ] Know all intermediate operations
- [ ] Know all terminal operations
- [ ] Understand Optional handling
- [ ] Practice method references
- [ ] Understand collectors
- [ ] Know when to use parallel streams
- [ ] Practice debugging with peek()
- [ ] Understand performance implications
- [ ] Can write custom collectors
- [ ] Know common pitfalls
- [ ] Practice real-world scenarios
