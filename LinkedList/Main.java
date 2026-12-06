package LinkedList;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        // --- Способ 1: через наш ListNode ---
        System.out.println("=== Через ListNode и Solution ===");

        ListNode l1_ex1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode l2_ex1 = new ListNode(1, new ListNode(3, new ListNode(4)));
        System.out.print("Example 1: ");
        printList(solution.mergeTwoLists(l1_ex1, l2_ex1));

        System.out.print("Example 2: ");
        printList(solution.mergeTwoLists(null, null));

        System.out.print("Example 3: ");
        printList(solution.mergeTwoLists(null, new ListNode(0)));

        // --- Способ 2: через встроенный LinkedList и Collections ---
        System.out.println("\n=== Через LinkedList и Collections ===");

        LinkedList<Integer> list1 = new LinkedList<>(Arrays.asList(1, 2, 4));
        LinkedList<Integer> list2 = new LinkedList<>(Arrays.asList(1, 3, 4));
        list1.addAll(list2);
        Collections.sort(list1);
        System.out.println("Example 1: " + list1);

        LinkedList<Integer> list3 = new LinkedList<>();
        LinkedList<Integer> list4 = new LinkedList<>();
        list3.addAll(list4);
        Collections.sort(list3);
        System.out.println("Example 2: " + list3);

        LinkedList<Integer> list5 = new LinkedList<>();
        LinkedList<Integer> list6 = new LinkedList<>(Collections.singletonList(0));
        list5.addAll(list6);
        Collections.sort(list5);
        System.out.println("Example 3: " + list5);
    }

    public static void printList(ListNode head) {
        System.out.print("[");
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) {
                System.out.print(", ");
            }
            head = head.next;
        }
        System.out.println("]");
    }
}
