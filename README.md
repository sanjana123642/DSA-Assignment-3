# DSA-II Programming Assignment 3: Advanced Linked Lists

Detecting and removing a loop in a singly linked list, and removing the Nth node from the end.

**Author:** Sanjana Bashya  
**Course:** DSA-II, B.Tech CSE (AY 2026-27)  
**Language:** Java

---

## Files

| File | Description |
|---|---|
| `LinkedListAssignment.java` | `Node` class, three functions, helpers and test cases |
| `DSA_II_Assignment_3_Report.docx` | Dry runs, test results, complexity analysis and terminal output |
| `README.md` | Project overview and instructions |

## How to Run

Requires a Java Development Kit (JDK). Open a terminal in the project folder and run:

```bash
javac LinkedListAssignment.java
java LinkedListAssignment
```

## Functions

### Part A: Detect and Remove a Loop

- **`boolean hasLoop(Node head)`**
  Moves `slow` by 1 node and `fast` by 2 nodes. If they meet, the list has a loop.

- **`void removeLoop(Node head)`**
  1. Finds where `slow` and `fast` meet. If they never meet, it does nothing.
  2. Moves `slow` to the head, then moves both 1 node at a time to find the loop start.
  3. Finds the last node of the loop and sets its `next` to `null`.

### Part B: Remove the Nth Node from the End

- **`Node removeNth(Node head, int n)`**
  Starts two pointers on a dummy node and moves `fast` ahead by `n` nodes. Both then move together until `fast` is on the last node, so `slow` is just before the node to remove. Returns the new head.
  Assumes `1 <= n <= length of the list`.

### Helper Functions

| Helper | Purpose |
|---|---|
| `buildList(values, pos)` | Builds a list; the last node links to index `pos` (`-1` means no loop) |
| `listToString(head)` | Converts a loop-free list to text |
| `printList(head)` | Prints a loop-free list |

## Sample Input and Output

```text
Input : values = [3, 2, 0, -4], pos = 1
Output: hasLoop          : true
        after removeLoop : 3 -> 2 -> 0 -> -4 -> null

Input : list = [1, 2, 3, 4, 5], n = 2
Output: removeNth        : 1 -> 2 -> 3 -> 5 -> null
```

## Complexity

| Function | Time | Extra Memory |
|---|---|---|
| `hasLoop` | O(n) | O(1) |
| `removeLoop` | O(n) | O(1) |
| `removeNth` | O(L) | O(1) |

Here `n` and `L` are the number of nodes in the list.

## Test Results

| # | Input | Expected Result | Status |
|---|---|---|---|
| 1 | `[3,2,0,-4]`, pos = 1 | Loop found and removed | Pass |
| 2 | `[1,2]`, pos = 0 | Loop found and removed | Pass |
| 3 | `[7]`, pos = 0 | Loop found and removed | Pass |
| 4 | `[1,2,3,4,5]`, pos = 4 | Loop found and removed | Pass |
| 5 | `[1,2,3,4,5]`, pos = -1 | No loop, list unchanged | Pass |
| 6 | `[]`, pos = -1 | No loop, no error | Pass |
| 7 | `[1,2,3,4,5]`, n = 2 | `[1,2,3,5]` | Pass |
| 8 | `[1]`, n = 1 | `[]` | Pass |
| 9 | `[1,2]`, n = 1 | `[1]` | Pass |
| 10 | `[1,2]`, n = 2 | `[2]` | Pass |
| 11 | `[10,20,30]`, n = 3 | `[20,30]` | Pass |

**Total: 11 / 11 passed**

## Constraints Followed

- Custom `Node` class; the built-in `LinkedList` is not used.
- Loop detection and removal use only pointers (no `HashSet`, no visited flag).
- `pos` is used only to build the test lists.
