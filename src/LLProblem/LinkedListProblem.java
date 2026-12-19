package LLProblem;

public class LinkedListProblem {

    /*
     *  1. Reverse a linked list
     *  Difficulty: Easy
     *  Description: Reverse a singly linked list.
     * */

    private static Node reverseLinkedList(Node head) {
        Node prev = null;
        Node current = head;

        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev; // New head of the reversed list
    }

    /*
     *  2. Delete a node in a linked list
     *  Difficulty: Easy
     *  Description: Write a function to delete a node in a singly linked list, given only access to that node.
     *  Note: The node to be deleted is guaranteed to not be the last node in the list.
     * */
    // This function deletes a node in a singly linked list given only access to that node.
    // which node is to be deleted is passed as an argument.
    private static Node deleteNode(Node node) {
        if (node == null || node.next == null) {
            return null; // Cannot delete the last node
        }
        node.val = node.next.val; // Copy the value from the next node
        node.next = node.next.next; // Bypass the next node
        return node; // Return the modified node
    }

    /*
     *  3. Sort a linked list
     *  Difficulty: Medium
     *  Description: Sort a linked list in O(n log n) time and O(1) space complexity.
     *  Note: You may not modify the values in the list's nodes, only nodes itself may be changed.
     * */

    private static Node sortList(Node head) {
        // check edge cases
        if (head == null || head.next == null) {
            return head;
        }

        Node slow = head;
        Node fast = head;
        Node prev = null;

        // Use the fast and slow pointer technique to find the middle of the list
        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        prev.next = null; // Split the list into two halves

        Node l1 = sortList(head); // Sort the first half
        Node l2 = sortList(slow); // Sort the second half

        return mergeTwoLists(l1, l2); // Merge the two sorted halves
    }

    private static Node mergeTwoLists(Node l1, Node l2) {
        Node dummy = new Node(0);
        Node current = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                current.next = l1;
                l1 = l1.next;
            } else {
                current.next = l2;
                l2 = l2.next;
            }
            current = current.next; // Move the pointer to the next node
        }
        // If there are remaining nodes in either list, append them
        current.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }

    /*
     *  add two lists
     *  Difficulty: Medium
     *  Description: Given two non-empty linked lists representing two non-negative integers, add the two numbers and return it as a linked list.
     *  The digits are stored in reverse order, and each of their nodes contains a single digit.
     * */

    private static Node addTwoNumbers(Node l1, Node l2) {
        Node dummy = new Node(0);
        Node current = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;
            current.next = new Node(sum % 10);
            current = current.next;
        }

        return dummy.next;
    }


    /*
     *  4. Remove N-th node from the end of the list
     *  Difficulty: Medium
     *  Description: Given the head of a linked list, remove the n-th node from the end of the list and return its head.
     * * Note: The n-th node from the end is 1-indexed.
     * */

    private static Node removeNthNode(Node head, int n) {
        if (head == null || n <= 0) {
            return head; // Edge case: empty list or invalid n
        }

        Node dummy = new Node(0);
        dummy.next = head;
        Node first = dummy;
        Node second = dummy;

        // Move first n+1 steps ahead
        for (int i = 0; i <= n; i++) {
            if (first != null) {
                first = first.next;
            }
        }

        // Move both pointers until first reaches the end
        while (first != null) {
            first = first.next;
            second = second.next;
        }

        // Remove the n-th node from the end
        second.next = second.next.next;

        return dummy.next; // Return the modified list
    }

    /*
     *  Approach 2
     * 4. Remove N-th node from the end of the list
     * */

    private static Node removeNthNode2(Node head, int n) {
        // find the length of the linked list
        int length = findLength(head);
        int removeIndex = length - n;
        // remove the node at the removeIndex
        return removeNodeAtIndex(head, removeIndex);
    }

    private static Node removeNodeAtIndex(Node head, int index) {
        if (index == 0) return head.next;

        Node prevNode = findNthNode(head, index - 1);

        prevNode.next = prevNode.next.next;
        return head; // Return the head of the modified list
    }

    private static Node findNthNode(Node head, int index) {
        int k = 0;
        while (k < index) {
            head = head.next;
            k++;
        }
        return head;
    }

    private static int findLength(Node head) {
        int length = 0;
        while (head != null) {
            length++;
            head = head.next;
        }
        return length;
    }

    /*
     *  Remove ith(0-indexed) Node from Beginning of List
     *  Difficulty: Easy
     *  Description: Given the head of a linked list, remove the i-th node from the beginning of the list and return its head.
     * */

    private static Node removeIthNodeFromBeginning(Node head, int n) {
        if (head == null || n < 0) {
            return head; // Edge case: empty list or invalid index
        }
        if (n == 0) {
            return head.next; // Remove the head node
        }
        Node dummy = new Node(0);
        dummy.next = head;
        Node current = dummy;

        for (int i = 0; i < n; i++) {
            if (current.next == null) {
                return dummy.next;
            }
            current = current.next; // Move to the n-th node
        }

        if (current.next == null) {
            return dummy.next; // If n is greater than the length of the list, return the original list
        }

        if (current.next == null) {
            return dummy.next; // If n is greater than the length of the list, return the original list
        }

        current.next = current.next.next; // Remove the n-th node
        return dummy.next; // Return the modified list
    }


    private static Node createList(int[] values) {
        if (values == null || values.length == 0) {
            return null;
        }
        Node head = new Node(values[0]);
        Node current = head;

        for (int i = 1; i < values.length; i++) {
            current.next = new Node(values[i]);
            current = current.next;
        }
        return head;
    }

    private static void printList(Node head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    private static Node deleteNode(Node head, int key) {
        if (head == null) {
            return null;
        }
        // if the head node is the one to be deleted
        if (head.val == key) {
            return head.next;
        }
        Node current = head;
        // traverse the list to find the node to delete
        while (current.next != null) {
            if (current.next.val == key) {
                current.next = current.next.next; // delete the node
                return head; // return the head of the modified list
            }
            current = current.next; // move to the next node
        }

        return head; // return the head if the key was not found
    }

    private static Node insertNodeAtEnd(Node head, int i) {
        if (head == null) {
            return new Node(i);
        }
        Node current = head;
        // Traverse to the end of the list
        while (current.next != null) {
            current = current.next;
        }
        current.next = new Node(i);
        return head;
    }

    private static Node insertNodeAtBeginning(Node head, int i) {
        Node newNode = new Node(i);
        newNode.next = head; // point the new node to the current head
        return newNode; // return the new head
    }


    public static void main(String[] args) {
        // create a linked list: 1 -> 2 -> 3 -> 4 -> 5
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        System.out.println("Created linked list:");
        printList(head);

        Node listnode1 = createList(new int[]{1, 2, 3, 4, 5});
        printList(listnode1);

        // delete node with value 3
        Node updatedNode = deleteNode(head, 3);
        System.out.println("Linked list after deleting node with value 3:");
        printList(updatedNode);

        // insert node at the end
        System.out.println("Linked list after insert:");
        Node listnode2 = insertNodeAtEnd(updatedNode, 3);
        printList(listnode2);

        // insert node at the beginning
        System.out.println("Linked list after inserting 0 at the beginning:");
        Node listnode3 = insertNodeAtBeginning(listnode2, 0);
        printList(listnode3);

        // any basic operations can be tested here
        // For example, reversing the linked list can be added here
        // how to reverse a linked list
        Node reversedHead = reverseLinkedList(listnode3);
        System.out.println("Reversed linked list:");
        printList(reversedHead);

        // Deleting a node in the linked list
        Node nodeToDelete = reversedHead.next; // Let's delete the second node (value 0)
        Node deletedNode = deleteNode(nodeToDelete);
        System.out.println("Linked list after deleting node with value 0:");
        printList(reversedHead); // Print the list after deletion


        // Sorting the linked list
        Node unsortedList = createList(new int[]{4, 2, 1, 3, 5});
        System.out.println("Unsorted linked list:");
        printList(unsortedList);
        Node sortedList = sortList(unsortedList);
        System.out.println("Sorted linked list:");
        printList(sortedList);

        // Adding two numbers represented by linked lists
        Node l1 = createList(new int[]{2, 4, 3}); // Represents the number 342
        Node l2 = createList(new int[]{5, 6, 4}); // Represents the number 465
        System.out.println("Adding two linked lists representing numbers:");
        Node sumList = addTwoNumbers(l1, l2);
        System.out.println("Sum of the two linked lists:");
        printList(sumList);
        // [9,9,9,9,9,9,9] ,[9,9,9,9]
        Node l3 = createList(new int[]{9, 9, 9, 9, 9, 9, 9});
        Node l4 = createList(new int[]{9, 9, 9, 9});
        System.out.println("Adding two linked lists representing numbers:");
        Node sumList2 = addTwoNumbers(l3, l4);
        System.out.println("Sum of the two linked lists:");
        printList(sumList2);


        // remove nth node from the end of the list
        Node listToRemoveFrom = createList(new int[]{1, 2, 3, 4, 5});
        System.out.println("Original list before removing nth node from the end:");
        printList(listToRemoveFrom);
        int n = 2; // Remove the 2nd node from the end
        Node modifiedList = removeNthNode(listToRemoveFrom, n);
        System.out.println("List after removing the " + n + "-th node from the end:");
        printList(modifiedList);

        // Using the second approach to remove nth node from the end of the list
        Node listToRemoveFrom2 = createList(new int[]{1});
        System.out.println("Original list before removing nth node from the end using second approach:");
        printList(listToRemoveFrom2);
        int n2 = 1; // Remove the 3rd node from the end
        Node modifiedList2 = removeNthNode2(listToRemoveFrom2, n2);
        System.out.println("List after removing the " + n2 + "-th node from the end using second approach:");
        printList(modifiedList2);

        // Remove the 0-th node from the beginning of the list
        Node listToRemoveFrom3 = createList(new int[]{1, 2, 3, 4, 5});
        System.out.println("Original list before removing 0-th node from the beginning:");
        printList(listToRemoveFrom3);
        int n3 = 0; // Remove the 0-th node from the beginning
        Node modifiedList3 = removeIthNodeFromBeginning(listToRemoveFrom3, n3);
        System.out.println("List after removing the " + n3 + "-th node from the beginning:");
        printList(modifiedList3);
    }
}
