/**
 *
 * @author lyh
 * @implNote
 * @since 2025-10-15
 */
public class Node<T> {
	
	 T data;
	private Node<T> left;
	private Node<T> right;
	
	public Node(T data, Node<T> left, Node<T> right) {
		this.data = data;
		this.left = left;
		this.right = right;
	}
	
	
	public Node<T> getNode() {
		return this;
	}
	
	public Node<T> getLeft() {
		return left;
	}
	
	public Node<T> getRight() {
		return right;
	}
}
