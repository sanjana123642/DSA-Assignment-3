import java.util.Arrays;

public class LinkedListAssignment {

    // ---------------- Part A: Detect and remove a loop ----------------

    // Returns true if the list has a loop.
    // Time: O(n), because fast reaches null or meets slow within about n rounds.
    // Extra memory: O(1), because only two pointers are used.
    static boolean hasLoop(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;          // 1 step
            fast = fast.next.next;     // 2 steps
            if (slow == fast) {
                return true;
            }
        }
        return false;                  // fast reached the end
    }

    // Removes the loop (if any) so that the list ends at null.
    // Time: O(n), because each of the three steps takes at most about n moves.
    // Extra memory: O(1), because only a few pointers are used.
    static void removeLoop(Node head) {
        Node slow = head;
        Node fast = head;
        boolean found = false;

        // (a) Move until slow and fast meet
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                found = true;
                break;
            }
        }
        if (!found) {
            return;                    // no loop, nothing to do
        }

        // (b) Move slow to head; the next meeting point is the loop start
        slow = head;
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }
        Node loopStart = slow;

        // (c) Find the last node of the loop and cut its link
        Node last = loopStart;
        while (last.next != loopStart) {
            last = last.next;
        }
        last.next = null;
    }

    // ---------------- Part B: Remove Nth node from the end ----------------

    // Removes the nth node from the end and returns the new head.
    // Assumes 1 <= n <= length of the list.
    // Time: O(L) for list length L, because each pointer crosses the list at most once.
    // Extra memory: O(1), because only a dummy node and two pointers are used.
    static Node removeNth(Node head, int n) {
        Node dummy = new Node(0);
        dummy.next = head;
        Node slow = dummy;
        Node fast = dummy;

        // Move fast n nodes ahead
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // Move both until fast is on the last node
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // slow is just before the node to remove
        slow.next = slow.next.next;
        return dummy.next;
    }

    // ---------------- Helpers ----------------

    // Builds a list from values; the last node links to index pos (-1 = no loop).
    static Node buildList(int[] values, int pos) {
        Node head = null;
        Node tail = null;
        Node loopTarget = null;

        for (int i = 0; i < values.length; i++) {
            Node node = new Node(values[i]);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
            if (i == pos) {
                loopTarget = node;
            }
        }
        if (tail != null) {
            tail.next = loopTarget;    // stays null when pos = -1
        }
        return head;
    }

    // Converts a list (without a loop) to text, e.g. 1 -> 2 -> null
    static String listToString(Node head) {
        StringBuilder sb = new StringBuilder();
        for (Node current = head; current != null; current = current.next) {
            sb.append(current.value).append(" -> ");
        }
        return sb.append("null").toString();
    }

    // Prints a list (without a loop).
    static void printList(Node head) {
        System.out.println(listToString(head));
    }

    // ---------------- Test runners ----------------

    static boolean testLoop(int number, int[] values, int pos, boolean expectedLoop) {
        Node head = buildList(values, pos);

        System.out.println("Test " + number + ": values = " + Arrays.toString(values)
                + ", pos = " + pos);
        boolean result = hasLoop(head);
        System.out.println("  hasLoop          : " + result);

        removeLoop(head);
        System.out.print("  after removeLoop : ");
        printList(head);

        // After removal the list must equal the original values with no loop
        String expectedList = listToString(buildList(values, -1));
        boolean passed = result == expectedLoop
                && !hasLoop(head)
                && listToString(head).equals(expectedList);
        System.out.println("  Result           : " + (passed ? "PASS" : "FAIL") + "\n");
        return passed;
    }

    static boolean testNth(int number, int[] values, int n, int[] expected) {
        Node head = buildList(values, -1);

        System.out.println("Test " + number + ": list = " + Arrays.toString(values)
                + ", n = " + n);
        head = removeNth(head, n);
        System.out.print("  removeNth        : ");
        printList(head);

        boolean passed = listToString(head).equals(listToString(buildList(expected, -1)));
        System.out.println("  Result           : " + (passed ? "PASS" : "FAIL") + "\n");
        return passed;
    }

    public static void main(String[] args) {
        int passed = 0;

        System.out.println("===== Part A: Detect and Remove Loop =====\n");
        if (testLoop(1, new int[]{3, 2, 0, -4}, 1, true)) passed++;
        if (testLoop(2, new int[]{1, 2}, 0, true)) passed++;
        if (testLoop(3, new int[]{7}, 0, true)) passed++;
        if (testLoop(4, new int[]{1, 2, 3, 4, 5}, 4, true)) passed++;
        if (testLoop(5, new int[]{1, 2, 3, 4, 5}, -1, false)) passed++;
        if (testLoop(6, new int[]{}, -1, false)) passed++;

        System.out.println("===== Part B: Remove Nth Node From End =====\n");
        if (testNth(7, new int[]{1, 2, 3, 4, 5}, 2, new int[]{1, 2, 3, 5})) passed++;
        if (testNth(8, new int[]{1}, 1, new int[]{})) passed++;
        if (testNth(9, new int[]{1, 2}, 1, new int[]{1})) passed++;
        if (testNth(10, new int[]{1, 2}, 2, new int[]{2})) passed++;
        if (testNth(11, new int[]{10, 20, 30}, 3, new int[]{20, 30})) passed++;

        System.out.println("Total passed: " + passed + " / 11");
    }
}

// A node of a singly linked list
class Node {
    int value;
    Node next;

    Node(int value) {
        this.value = value;
        this.next = null;
    }
}