package LLProblem;

public class InsertIntoCircularSortedList {
    public Node insert(Node head, int insertVal) {
        Node newNode = new Node(insertVal);

        // case 1: empty check
        if (head == null) {
            newNode.next = newNode; // Point to itself
            return newNode; // New node is the only node in the list
        }

        Node current = head;
        while (true) {
            // Case 2.1: Insert between two increasing values
            if (current.val <= insertVal && insertVal <= current.next.val) {
                break;
            }

            // Case 2.2: At the turning point (largest → smallest)
            if (current.val > current.next.val) {
                if (insertVal >= current.val || insertVal <= current.next.val) {
                    break;
                }
            }
            current = current.next;
            // Case 3: All values are the same or didn't find spot → insert anywhere
            if (current == head) {
                break;
            }
        }

        // Insert the new node
        newNode.next = current.next;
        current.next = newNode;
        return head; // Return the original head of the list
    }
}
