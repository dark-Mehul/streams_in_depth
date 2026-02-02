# Java Streams Practice Workbook

## How to Use This Workbook
1. Start from Level 1 and complete all exercises
2. Try to solve without looking at solutions
3. Compare your solution with the provided one
4. Understand why the solution works
5. Move to next level only after mastering current level

---

## Level 1: Foundation Exercises

### Exercise 1: Basic Filtering
**Problem**: Given a list of integers, filter out all odd numbers.
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
// Your code here
```

**Expected Output**: `[2, 4, 6, 8, 10]`

<details>
<summary>Solution</summary>

```java
List<Integer> evenNumbers = numbers.stream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());
```
</details>

---

### Exercise 2: Transformation
**Problem**: Convert all strings to uppercase.
```java
List<String> names = Arrays.asList("alice", "bob", "charlie", "david");
// Your code here
```

**Expected Output**: `["ALICE", "BOB", "CHARLIE", "DAVID"]`

<details>
<summary>Solution</summary>

```java
List<String> upperNames = names.stream()
    .map(String::toUpperCase)
    .collect(Collectors.toList());
```
</details>

---

### Exercise 3: Aggregation
**Problem**: Find the sum of all numbers.
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
// Your code here
```

**Expected Output**: `15`

<details>
<summary>Solution</summary>

```java
// Method 1: Using sum()
int sum = numbers.stream()
    .mapToInt(Integer::intValue)
    .sum();

// Method 2: Using reduce()
int sum = numbers.stream()
    .reduce(0, Integer::sum);
```
</details>

---

### Exercise 4: Counting
**Problem**: Count how many strings start with 'A'.
```java
List<String> words = Arrays.asList("Apple", "Banana", "Avocado", "Cherry", "Apricot");
// Your code here
```

**Expected Output**: `3`

<details>
<summary>Solution</summary>

```java
long count = words.stream()
    .filter(w -> w.startsWith("A"))
    .count();
```
</details>

---

### Exercise 5: Removing Duplicates
**Problem**: Remove duplicate elements from the list.
```java
List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5);
// Your code here
```

**Expected Output**: `[1, 2, 3, 4, 5]`

<details>
<summary>Solution</summary>

```java
List<Integer> unique = numbers.stream()
    .distinct()
    .collect(Collectors.toList());
```
</details>

---

### Exercise 6: Sorting
**Problem**: Sort strings by length in descending order.
```java
List<String> words = Arrays.asList("apple", "pie", "banana", "strawberry");
// Your code here
```

**Expected Output**: `["strawberry", "banana", "apple", "pie"]`

<details>
<summary>Solution</summary>

```java
List<String> sorted = words.stream()
    .sorted(Comparator.comparing(String::length).reversed())
    .collect(Collectors.toList());
```
</details>

---

### Exercise 7: Limiting Results
**Problem**: Get the first 3 even numbers.
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
// Your code here
```

**Expected Output**: `[2, 4, 6]`

<details>
<summary>Solution</summary>

```java
List<Integer> first3Evens = numbers.stream()
    .filter(n -> n % 2 == 0)
    .limit(3)
    .collect(Collectors.toList());
```
</details>

---

### Exercise 8: Matching
**Problem**: Check if all numbers are positive.
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
// Your code here
```

**Expected Output**: `true`

<details>
<summary>Solution</summary>

```java
boolean allPositive = numbers.stream()
    .allMatch(n -> n > 0);
```
</details>

---

### Exercise 9: Finding Maximum
**Problem**: Find the longest string.
```java
List<String> words = Arrays.asList("cat", "elephant", "dog", "butterfly");
// Your code here
```

**Expected Output**: `Optional[butterfly]`

<details>
<summary>Solution</summary>

```java
Optional<String> longest = words.stream()
    .max(Comparator.comparing(String::length));
```
</details>

---

### Exercise 10: Joining
**Problem**: Join all strings with a comma separator.
```java
List<String> words = Arrays.asList("Java", "Python", "JavaScript", "C++");
// Your code here
```

**Expected Output**: `"Java, Python, JavaScript, C++"`

<details>
<summary>Solution</summary>

```java
String joined = words.stream()
    .collect(Collectors.joining(", "));
```
</details>

---

## Level 2: Intermediate Exercises

### Exercise 11: Complex Filtering
**Problem**: From a list of employees, get names of those in IT department with salary > 50000.
```java
class Employee {
    String name;
    String department;
    double salary;
    // constructor, getters
}

List<Employee> employees = Arrays.asList(
    new Employee("Alice", "IT", 60000),
    new Employee("Bob", "HR", 45000),
    new Employee("Charlie", "IT", 55000),
    new Employee("David", "IT", 48000)
);
// Your code here
```

**Expected Output**: `["Alice", "Charlie"]`

<details>
<summary>Solution</summary>

```java
List<String> names = employees.stream()
    .filter(e -> e.getDepartment().equals("IT"))
    .filter(e -> e.getSalary() > 50000)
    .map(Employee::getName)
    .collect(Collectors.toList());
```
</details>

---

### Exercise 12: Grouping
**Problem**: Group employees by department.
```java
// Using same Employee class and list from Exercise 11
// Your code here
```

**Expected Output**: `{IT=[Alice, Charlie, David], HR=[Bob]}`

<details>
<summary>Solution</summary>

```java
Map<String, List<String>> byDepartment = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.mapping(Employee::getName, Collectors.toList())
    ));
```
</details>

---

### Exercise 13: Calculating Averages
**Problem**: Calculate average salary per department.
```java
// Using same Employee class and list
// Your code here
```

**Expected Output**: `{IT=54333.33, HR=45000.0}`

<details>
<summary>Solution</summary>

```java
Map<String, Double> avgSalaryByDept = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.averagingDouble(Employee::getSalary)
    ));
```
</details>

---

### Exercise 14: Top N Elements
**Problem**: Get the top 3 highest paid employees.
```java
List<Employee> employees = Arrays.asList(
    new Employee("Alice", "IT", 60000),
    new Employee("Bob", "HR", 45000),
    new Employee("Charlie", "IT", 75000),
    new Employee("David", "IT", 48000),
    new Employee("Eve", "HR", 80000)
);
// Your code here
```

**Expected Output**: `[Eve, Charlie, Alice]`

<details>
<summary>Solution</summary>

```java
List<Employee> top3 = employees.stream()
    .sorted(Comparator.comparing(Employee::getSalary).reversed())
    .limit(3)
    .collect(Collectors.toList());
```
</details>

---

### Exercise 15: FlatMap
**Problem**: Get all unique words from all sentences.
```java
List<String> sentences = Arrays.asList(
    "Hello world",
    "Hello Java",
    "Stream API"
);
// Your code here
```

**Expected Output**: `["Hello", "world", "Java", "Stream", "API"]`

<details>
<summary>Solution</summary>

```java
List<String> words = sentences.stream()
    .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
    .distinct()
    .collect(Collectors.toList());
```
</details>

---

### Exercise 16: Partitioning
**Problem**: Partition numbers into even and odd.
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
// Your code here
```

**Expected Output**: `{false=[1, 3, 5, 7, 9], true=[2, 4, 6, 8]}`

<details>
<summary>Solution</summary>

```java
Map<Boolean, List<Integer>> partitioned = numbers.stream()
    .collect(Collectors.partitioningBy(n -> n % 2 == 0));
```
</details>

---

### Exercise 17: Converting to Map
**Problem**: Convert list of employees to a map with employee ID as key.
```java
class Employee {
    int id;
    String name;
    // constructor, getters
}

List<Employee> employees = Arrays.asList(
    new Employee(1, "Alice"),
    new Employee(2, "Bob"),
    new Employee(3, "Charlie")
);
// Your code here
```

**Expected Output**: `{1=Alice, 2=Bob, 3=Charlie}`

<details>
<summary>Solution</summary>

```java
Map<Integer, String> empMap = employees.stream()
    .collect(Collectors.toMap(
        Employee::getId,
        Employee::getName
    ));
```
</details>

---

### Exercise 18: Frequency Count
**Problem**: Count frequency of each word.
```java
List<String> words = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "apple");
// Your code here
```

**Expected Output**: `{apple=3, banana=2, cherry=1}`

<details>
<summary>Solution</summary>

```java
Map<String, Long> frequency = words.stream()
    .collect(Collectors.groupingBy(
        Function.identity(),
        Collectors.counting()
    ));
```
</details>

---

### Exercise 19: Finding Duplicates
**Problem**: Find all duplicate elements.
```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 3, 5, 6, 3);
// Your code here
```

**Expected Output**: `[2, 3]`

<details>
<summary>Solution</summary>

```java
Set<Integer> seen = new HashSet<>();
Set<Integer> duplicates = numbers.stream()
    .filter(n -> !seen.add(n))
    .collect(Collectors.toSet());
```
</details>

---

### Exercise 20: Second Highest
**Problem**: Find the second highest salary.
```java
List<Integer> salaries = Arrays.asList(50000, 60000, 70000, 80000, 90000);
// Your code here
```

**Expected Output**: `Optional[80000]`

<details>
<summary>Solution</summary>

```java
Optional<Integer> secondHighest = salaries.stream()
    .distinct()
    .sorted(Comparator.reverseOrder())
    .skip(1)
    .findFirst();
```
</details>

---

## Level 3: Advanced Exercises

### Exercise 21: Multi-level Grouping
**Problem**: Group employees by department, then by level, then count.
```java
class Employee {
    String name;
    String department;
    String level;  // "Junior", "Senior"
    // constructor, getters
}

List<Employee> employees = Arrays.asList(
    new Employee("Alice", "IT", "Senior"),
    new Employee("Bob", "IT", "Junior"),
    new Employee("Charlie", "HR", "Senior"),
    new Employee("David", "IT", "Senior"),
    new Employee("Eve", "HR", "Junior")
);
// Your code here
```

**Expected Output**: `{IT={Senior=2, Junior=1}, HR={Senior=1, Junior=1}}`

<details>
<summary>Solution</summary>

```java
Map<String, Map<String, Long>> result = employees.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.groupingBy(
            Employee::getLevel,
            Collectors.counting()
        )
    ));
```
</details>

---

### Exercise 22: Max by Group
**Problem**: Find employee with maximum salary in each department.
```java
class Employee {
    String name;
    String department;
    double salary;
    // constructor, getters
}

List<Employee> employees = Arrays.asList(
    new Employee("Alice", "IT", 60000),
    new Employee("Bob", "HR", 45000),
    new Employee("Charlie", "IT", 75000),
    new Employee("David", "HR", 50000)
);
// Your code here
```

**Expected Output**: `{IT=Charlie, HR=David}`

<details>
<summary>Solution</summary>

```java
Map<String, Employee> maxSalaryByDept = employees.stream()
    .collect(Collectors.toMap(
        Employee::getDepartment,
        Function.identity(),
        BinaryOperator.maxBy(Comparator.comparing(Employee::getSalary))
    ));
```
</details>

---

### Exercise 23: Nested Collections
**Problem**: Get all phone numbers from all customers.
```java
class Customer {
    String name;
    List<String> phoneNumbers;
    // constructor, getters
}

List<Customer> customers = Arrays.asList(
    new Customer("Alice", Arrays.asList("123", "456")),
    new Customer("Bob", Arrays.asList("789")),
    new Customer("Charlie", Arrays.asList("012", "345", "678"))
);
// Your code here
```

**Expected Output**: `["123", "456", "789", "012", "345", "678"]`

<details>
<summary>Solution</summary>

```java
List<String> allPhones = customers.stream()
    .flatMap(c -> c.getPhoneNumbers().stream())
    .collect(Collectors.toList());
```
</details>

---

### Exercise 24: Custom Sorting
**Problem**: Sort employees by salary descending, then by name ascending.
```java
List<Employee> employees = Arrays.asList(
    new Employee("Charlie", "IT", 60000),
    new Employee("Alice", "IT", 60000),
    new Employee("Bob", "HR", 70000),
    new Employee("David", "IT", 50000)
);
// Your code here
```

<details>
<summary>Solution</summary>

```java
List<Employee> sorted = employees.stream()
    .sorted(Comparator
        .comparing(Employee::getSalary).reversed()
        .thenComparing(Employee::getName))
    .collect(Collectors.toList());
```
</details>

---

### Exercise 25: Combining Multiple Conditions
**Problem**: From transactions, get IDs of all transactions from "ELECTRONICS" category with amount > 1000, sorted by amount.
```java
class Transaction {
    int id;
    String category;
    double amount;
    // constructor, getters
}

List<Transaction> transactions = Arrays.asList(
    new Transaction(1, "ELECTRONICS", 1500),
    new Transaction(2, "CLOTHING", 800),
    new Transaction(3, "ELECTRONICS", 1200),
    new Transaction(4, "ELECTRONICS", 900),
    new Transaction(5, "ELECTRONICS", 2000)
);
// Your code here
```

**Expected Output**: `[3, 1, 5]`

<details>
<summary>Solution</summary>

```java
List<Integer> ids = transactions.stream()
    .filter(t -> t.getCategory().equals("ELECTRONICS"))
    .filter(t -> t.getAmount() > 1000)
    .sorted(Comparator.comparing(Transaction::getAmount))
    .map(Transaction::getId)
    .collect(Collectors.toList());
```
</details>

---

### Exercise 26: Statistics Collection
**Problem**: Calculate min, max, average, sum, and count of all salaries in one pass.
```java
List<Double> salaries = Arrays.asList(50000.0, 60000.0, 70000.0, 80000.0);
// Your code here
```

**Expected Output**: Count, Sum, Min, Average, Max

<details>
<summary>Solution</summary>

```java
DoubleSummaryStatistics stats = salaries.stream()
    .mapToDouble(Double::doubleValue)
    .summaryStatistics();

System.out.println("Count: " + stats.getCount());
System.out.println("Sum: " + stats.getSum());
System.out.println("Min: " + stats.getMin());
System.out.println("Average: " + stats.getAverage());
System.out.println("Max: " + stats.getMax());
```
</details>

---

### Exercise 27: Common Elements
**Problem**: Find common elements between two lists.
```java
List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
List<Integer> list2 = Arrays.asList(4, 5, 6, 7, 8);
// Your code here
```

**Expected Output**: `[4, 5]`

<details>
<summary>Solution</summary>

```java
Set<Integer> set2 = new HashSet<>(list2);
List<Integer> common = list1.stream()
    .filter(set2::contains)
    .collect(Collectors.toList());
```
</details>

---

### Exercise 28: Reverse Words in Sentence
**Problem**: Reverse each word in a sentence while maintaining word order.
```java
String sentence = "Hello World Java Streams";
// Your code here
```

**Expected Output**: `"olleH dlroW avaJ smaertS"`

<details>
<summary>Solution</summary>

```java
String result = Arrays.stream(sentence.split(" "))
    .map(word -> new StringBuilder(word).reverse().toString())
    .collect(Collectors.joining(" "));
```
</details>

---

### Exercise 29: Conditional Accumulation
**Problem**: Calculate bonus: Senior employees get 2x salary as bonus, others get 1x.
```java
class Employee {
    String name;
    String level;
    double salary;
    // constructor, getters
}

List<Employee> employees = Arrays.asList(
    new Employee("Alice", "Senior", 60000),
    new Employee("Bob", "Junior", 40000),
    new Employee("Charlie", "Senior", 70000)
);
// Your code here - calculate total bonus
```

**Expected Output**: `300000.0` (120000 + 40000 + 140000)

<details>
<summary>Solution</summary>

```java
double totalBonus = employees.stream()
    .mapToDouble(emp -> 
        emp.getLevel().equals("Senior") ? emp.getSalary() * 2 : emp.getSalary()
    )
    .sum();
```
</details>

---

### Exercise 30: String to Character Frequency
**Problem**: Count frequency of each character in a string.
```java
String text = "hello world";
// Your code here
```

**Expected Output**: `{h=1, e=1, l=3, o=2, w=1, r=1, d=1, ' '=1}`

<details>
<summary>Solution</summary>

```java
Map<Character, Long> charFrequency = text.chars()
    .mapToObj(c -> (char) c)
    .collect(Collectors.groupingBy(
        Function.identity(),
        Collectors.counting()
    ));
```
</details>

---

## Level 4: Expert Exercises

### Exercise 31: Custom Collector
**Problem**: Implement a custom collector that creates a CSV string of employee names and salaries.
```java
List<Employee> employees = Arrays.asList(
    new Employee("Alice", 60000),
    new Employee("Bob", 50000),
    new Employee("Charlie", 70000)
);
// Your code here
// Expected: "Alice:60000,Bob:50000,Charlie:70000"
```

<details>
<summary>Solution</summary>

```java
String csv = employees.stream()
    .collect(Collector.of(
        StringBuilder::new,
        (sb, emp) -> {
            if (sb.length() > 0) sb.append(",");
            sb.append(emp.getName()).append(":").append(emp.getSalary());
        },
        (sb1, sb2) -> sb1.append(sb2),
        StringBuilder::toString
    ));
```
</details>

---

### Exercise 32: Nested Optional Handling
**Problem**: Find department of employee with given ID, return "Unknown" if not found.
```java
class Department {
    String name;
    // constructor, getters
}

class Employee {
    int id;
    String name;
    Optional<Department> department;
    // constructor, getters
}

List<Employee> employees = Arrays.asList(
    new Employee(1, "Alice", Optional.of(new Department("IT"))),
    new Employee(2, "Bob", Optional.empty()),
    new Employee(3, "Charlie", Optional.of(new Department("HR")))
);

int searchId = 2;
// Your code here
```

**Expected Output**: `"Unknown"`

<details>
<summary>Solution</summary>

```java
String deptName = employees.stream()
    .filter(e -> e.getId() == searchId)
    .findFirst()
    .flatMap(Employee::getDepartment)
    .map(Department::getName)
    .orElse("Unknown");
```
</details>

---

### Exercise 33: Parallel Processing Comparison
**Problem**: Compare performance of sequential vs parallel stream for large dataset.
```java
List<Integer> numbers = IntStream.rangeClosed(1, 1000000)
    .boxed()
    .collect(Collectors.toList());

// Implement both sequential and parallel versions
// Measure execution time for finding sum of squares
```

<details>
<summary>Solution</summary>

```java
// Sequential
long start = System.currentTimeMillis();
long sumSeq = numbers.stream()
    .mapToLong(n -> (long) n * n)
    .sum();
long seqTime = System.currentTimeMillis() - start;

// Parallel
start = System.currentTimeMillis();
long sumPar = numbers.parallelStream()
    .mapToLong(n -> (long) n * n)
    .sum();
long parTime = System.currentTimeMillis() - start;

System.out.println("Sequential: " + seqTime + "ms");
System.out.println("Parallel: " + parTime + "ms");
```
</details>

---

### Exercise 34: Complex Business Logic
**Problem**: Calculate total cost of all orders with discounts.
Rules:
- Orders > $1000 get 10% discount
- Electronics category gets additional 5% discount
- Premium customers get flat $50 off

```java
class Order {
    String customerId;
    String category;
    double amount;
    boolean isPremium;
    // constructor, getters
}

List<Order> orders = Arrays.asList(
    new Order("C1", "ELECTRONICS", 1500, true),
    new Order("C2", "CLOTHING", 800, false),
    new Order("C3", "ELECTRONICS", 1200, false)
);
// Your code here
```

<details>
<summary>Solution</summary>

```java
double totalCost = orders.stream()
    .mapToDouble(order -> {
        double price = order.getAmount();
        
        // 10% discount for > $1000
        if (price > 1000) {
            price *= 0.9;
        }
        
        // Additional 5% for electronics
        if (order.getCategory().equals("ELECTRONICS")) {
            price *= 0.95;
        }
        
        // $50 off for premium
        if (order.isPremium()) {
            price -= 50;
        }
        
        return Math.max(0, price);
    })
    .sum();
```
</details>

---

### Exercise 35: Pagination
**Problem**: Implement pagination - get page 2 with 3 items per page.
```java
List<String> items = Arrays.asList("A", "B", "C", "D", "E", "F", "G", "H", "I", "J");
int pageNumber = 2;  // 0-indexed
int pageSize = 3;
// Your code here
```

**Expected Output**: `["D", "E", "F"]`

<details>
<summary>Solution</summary>

```java
List<String> page = items.stream()
    .skip(pageNumber * pageSize)
    .limit(pageSize)
    .collect(Collectors.toList());
```
</details>

---

## Challenge: Real-World Scenarios

### Challenge 1: Order Processing System
Implement the following requirements:
1. Find total revenue by category
2. Find top 5 customers by total spending
3. Calculate average order value per customer
4. Find customers who ordered from multiple categories
5. Generate monthly revenue report

<details>
<summary>Data Setup</summary>

```java
class Order {
    String orderId;
    String customerId;
    String category;
    double amount;
    LocalDate date;
    // constructor, getters
}
```
</details>

---

### Challenge 2: Employee Analytics
Build an employee analytics system that:
1. Groups employees by department and level
2. Calculates salary statistics per department
3. Finds salary outliers (> 2 standard deviations)
4. Generates promotion recommendations (based on performance and tenure)
5. Creates a hierarchical org chart structure

---

### Challenge 3: Log Analysis System
Process application logs to:
1. Count errors per hour
2. Find top 10 error messages
3. Identify error patterns (sequences of errors)
4. Calculate error rate per component
5. Generate alerts for error spikes

---

## Performance Optimization Challenges

### Challenge 4: Optimize This Code
Given code that processes large datasets inefficiently. Optimize using streams:

```java
// Inefficient code
List<Employee> result = new ArrayList<>();
for (Employee emp : employees) {
    if (emp.getSalary() > 50000) {
        if (emp.getDepartment().equals("IT")) {
            Employee clone = new Employee(emp.getName(), emp.getDepartment(), emp.getSalary() * 1.1);
            result.add(clone);
        }
    }
}
Collections.sort(result, (e1, e2) -> 
    Double.compare(e2.getSalary(), e1.getSalary())
);
if (result.size() > 10) {
    result = result.subList(0, 10);
}
```

Optimize this using streams.

---

## Interview Simulation Questions

### Question 1
**Interviewer**: "Find the second most frequent element in a list."

### Question 2
**Interviewer**: "Given a list of transactions, group them by date and calculate running total."

### Question 3
**Interviewer**: "Implement a method that finds all anagrams in a list of words."

### Question 4
**Interviewer**: "Convert a flat list of employees to a hierarchical tree structure based on manager-employee relationship."

### Question 5
**Interviewer**: "Process a stream of stock prices and calculate moving average of last N prices."

---

## Answers to Interview Questions Available in Separate Section
Practice these on your own first before checking solutions!
