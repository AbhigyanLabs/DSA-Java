# Java DSA Practice

A collection of Java programs and problem-solving notes built while learning Data Structures and Algorithms. The repository is organised by topic and lesson groups, making it easier to revisit concepts and practise for coding interviews.

## Repository guide

| Folder | Topics |
|---|---|
| [1-17 (Basics)](./1-17%20(Basics)) | Java fundamentals, operators, type conversion, conditions, and basic programs |
| [18-28 (Array+Complexcity)](./18-28%20(Array%2BComplexcity)) | Arrays, matrices, prefix sums, frequency counting, and array problems |
| [27-40 (Recursion)](./27-40%20(Recursion)) | Recursion fundamentals and practice |
| [31-40 (Recursion)](./31-40%20(Recursion)) | Additional recursion exercises and interview questions |
| [41-52 (Searching+Sorting)](./41-52%20(Searching%2BSorting)) | Searching, sorting, and their applications |
| [53 (Strings)](./53%20(Strings)) | String manipulation and related problems |
| [54 (OOPS)](./54%20(OOPS)) | Object-oriented programming in Java |
| [55-57 (Linked List)](./55-57%20(Linked%20List)) | Linked-list implementations and operations |
| [58-60 (Stacks)](./58-60%20(Stacks)) | Stack concepts and expression-based exercises |
| [61-62 (Queues)](./61-62%20(Queues)) | Queue implementations and operations |
| [63 (Collection Frameworks)](./63%20(Collection%20Frameworks)) | Java Collections: List, Set, Queue, and Map examples |
| [64-66 (Hashmap & Hashset)](./64-66%20(Hashmap%20%26%20Hashset)) | Hash-based data structures and practice |
| [67-68 (Backtracking)](./67-68%20(Backtracking)) | Backtracking concepts and examples |
| [Accenture](./Accenture) | Company-specific coding practice |
| [Randoms](./Randoms) | Miscellaneous Java experiments and exercises |

> The numbered folder names follow the original lesson sequence. Some lesson ranges overlap because the material was added over time; the folders are kept as they are to preserve the existing learning history.

## Run a Java program

You can compile and run an individual example from the repository root. For example, to run the Hello World program:

```bash
javac "1-17 (Basics)/helloworld.java"
java -cp "1-17 (Basics)" helloworld
```

Replace the file path and class name with the example you want to run. Most programs are standalone examples, so compile one source file at a time.

**Requirements:** A Java Development Kit (JDK) installed and available on your terminal's `PATH`.

## Binary Search Toolkit

A quick reference to common binary-search patterns. The examples below assume an array sorted in ascending order unless stated otherwise.

### 1. Exact target search

Use an inclusive search range when looking for an exact index.

```java
static int binarySearch(int[] nums, int target) {
    int left = 0;
    int right = nums.length - 1;

    while (left <= right) {
        int mid = left + (right - left) / 2;

        if (nums[mid] == target) return mid;
        if (nums[mid] < target) left = mid + 1;
        else right = mid - 1;
    }

    return -1;
}
```

- Time: `O(log n)`
- Space: `O(1)`

### 2. Lower bound and upper bound

These boundary searches use a half-open range `[left, right)`, so they also work with an empty array.

**Lower bound:** first index whose value is greater than or equal to the target.

```java
static int lowerBound(int[] nums, int target) {
    int left = 0;
    int right = nums.length;

    while (left < right) {
        int mid = left + (right - left) / 2;

        if (nums[mid] < target) left = mid + 1;
        else right = mid;
    }

    return left;
}
```

**Upper bound:** first index whose value is strictly greater than the target.

```java
static int upperBound(int[] nums, int target) {
    int left = 0;
    int right = nums.length;

    while (left < right) {
        int mid = left + (right - left) / 2;

        if (nums[mid] <= target) left = mid + 1;
        else right = mid;
    }

    return left;
}
```

Both run in `O(log n)` time and `O(1)` extra space.

### 3. Search in a rotated sorted array (no duplicates)

At every step, one half is sorted. Identify that half and check whether the target lies inside it.

```java
static int searchRotated(int[] nums, int target) {
    int left = 0;
    int right = nums.length - 1;

    while (left <= right) {
        int mid = left + (right - left) / 2;

        if (nums[mid] == target) return mid;

        if (nums[left] <= nums[mid]) {
            if (nums[left] <= target && target < nums[mid]) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        } else {
            if (nums[mid] < target && target <= nums[right]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
    }

    return -1;
}
```

- Time: `O(log n)` when all values are distinct.
- Space: `O(1)`.

### 4. Find the minimum in a rotated sorted array

When duplicates are not present, compare the middle element with the rightmost element to decide which side contains the minimum.

```java
static int findMin(int[] nums) {
    if (nums.length == 0) {
        throw new IllegalArgumentException("Array must not be empty");
    }

    int left = 0;
    int right = nums.length - 1;

    while (left < right) {
        int mid = left + (right - left) / 2;

        if (nums[mid] > nums[right]) left = mid + 1;
        else right = mid;
    }

    return nums[left];
}
```

For arrays with duplicates, when `nums[mid] == nums[right]`, decrement `right` by one. This handles duplicates but can take `O(n)` time in the worst case.

### 5. Java's `Arrays.binarySearch()`

- Import it with `import java.util.Arrays;`.
- The array must be sorted before calling it.
- A non-negative result is the index of a matching element.
- A negative result encodes the insertion point as `-(insertionPoint + 1)`.
- It is not a replacement for rotated-array search.

## Array and two-pointer reference

The `Reference/ArrayAlgorithms.java` utility includes reusable implementations for:

- In-place array reversal and right rotation.
- Moving zeroes while preserving the order of non-zero values.
- Exclusive prefix sums using `long` to reduce overflow risk.
- Kadane's algorithm for the maximum non-empty subarray sum.
- Two Sum on a sorted array using two pointers.
- Sorted squares using two pointers, with `long` results for large values.

Compile and run the dependency-free tests:

```bash
javac Reference/ArrayAlgorithms.java Reference/ArrayAlgorithmsTest.java
java -cp Reference ArrayAlgorithmsTest
```

The two-pointer methods that require sorted input document that precondition in their method descriptions.

## Reusable Java implementation

The `Reference` folder contains a reusable implementation of the binary-search patterns covered above, along with a lightweight test class. It includes exact search, lower/upper bounds, first-and-last occurrence, rotated-array search, and minimum-value search.

Compile and run the examples from the repository root:

```bash
javac Reference/BinarySearchAlgorithms.java Reference/BinarySearchAlgorithmsTest.java
java -cp Reference BinarySearchAlgorithmsTest
```

The test class uses only the JDK, so no external testing library is required.

## Choosing the loop condition

| Problem type | Typical condition | Why |
|---|---|---|
| Exact target search | `left <= right` | The current element may still be the answer |
| Boundary search | `left < right` | The range shrinks until one boundary remains |
| Half-open range `[left, right)` | `left < right` | `right` is excluded from the search |

## Common mistakes to avoid

- Use `left + (right - left) / 2` to calculate the middle index safely.
- Update the search range with `mid + 1` or `mid - 1` when the middle element is excluded.
- Check array bounds before accessing `nums[mid - 1]` or `nums[mid + 1]`.
- Confirm whether the problem allows duplicates before choosing a rotated-array strategy.
- Handle empty arrays when writing reusable search methods.

## Contributing and feedback

This is a learning repository, so clear explanations, corrected examples, and well-tested Java solutions are welcome. When adding a solution, include a descriptive filename and keep each example focused on one concept.

---

Built and maintained by [AbhigyanLabs](https://github.com/AbhigyanLabs).

## Extended algorithm reference

The `Reference/` directory contains small, reusable Java implementations with dependency-free test harnesses. Each topic is kept in its own class so examples can be studied and reused independently.

| Reference class | Main patterns |
|---|---|
| [SortingAlgorithms](./Reference/SortingAlgorithms.java) | Insertion sort, merge sort, three-way quick sort |
| [StringAlgorithms](./Reference/StringAlgorithms.java) | Palindromes, anagrams, common prefix, word reversal, unique characters |
| [HashMapAlgorithms](./Reference/HashMapAlgorithms.java) | Two Sum, prefix-sum counting, frequencies, grouped anagrams |
| [StackAlgorithms](./Reference/StackAlgorithms.java) | Balanced brackets, next greater element, postfix evaluation, MinStack |
| [QueueAlgorithms](./Reference/QueueAlgorithms.java) | Circular queue, sliding-window maximum |
| [LinkedListAlgorithms](./Reference/LinkedListAlgorithms.java) | Reversal, cycle detection, middle node, nth-from-end removal, sorted merge |
| [RecursionAlgorithms](./Reference/RecursionAlgorithms.java) | Factorial, exponentiation, recursive binary search, digit sum, memoized Fibonacci |
| [BacktrackingAlgorithms](./Reference/BacktrackingAlgorithms.java) | Unique subsets, unique permutations, combination sum |
| [DynamicProgrammingAlgorithms](./Reference/DynamicProgrammingAlgorithms.java) | Climbing stairs, coin change, LIS, LCS, House Robber, unique paths |
| [TreeAlgorithms](./Reference/TreeAlgorithms.java) | Tree depth, inorder and level-order traversal, BST validation, inversion |
| [HeapAlgorithms](./Reference/HeapAlgorithms.java) | Kth largest, k-way merge, minimum rope connection cost |
| [GraphAlgorithms](./Reference/GraphAlgorithms.java) | BFS, DFS, shortest unweighted paths, Dijkstra, topological sort |
| [GreedyAlgorithms](./Reference/GreedyAlgorithms.java) | Jump Game, interval scheduling, interval merging, activity selection |

### Compile and run all reference tests

Use JDK 21 or later from the repository root:

```bash
javac -Xlint:all Reference/*Algorithms.java Reference/*AlgorithmsTest.java
for file in Reference/*AlgorithmsTest.java; do
  class=${file##*/}
  class=${class%.java}
  java -cp Reference "$class"
done
```

The test classes use plain Java assertions that throw on failure, so no test framework or third-party dependency is required. The reference methods document important input preconditions, mutation behavior, and edge-case handling where those details affect correctness.
