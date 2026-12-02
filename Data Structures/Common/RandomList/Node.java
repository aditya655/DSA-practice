package Common.RandomList;

// Linked list node with a random pointer: LeetCode's definition (used by Copy List with Random Pointer).
public class Node {
    public int val;
    public Node next;
    public Node random;
    public Node(int val) { this.val = val; this.next = null; this.random = null; }
}
