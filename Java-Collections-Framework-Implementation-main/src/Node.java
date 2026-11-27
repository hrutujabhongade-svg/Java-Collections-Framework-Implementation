package collections;

public class Node<E> {
	Node prev;
	E value;
	Node next;

	private Node() {
		// TODO Auto-generated constructor stub
	}

	public Node(Node prev, Node next, E value) {
		this.prev = prev;
		this.value = value;
		this.next = next;
	}

}
