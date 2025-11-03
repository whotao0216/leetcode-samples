/**
 *
 * @author lyh
 * @implNote
 * @since 2025-10-17
 */
public class ListNode {
	int val;
	ListNode next;
	ListNode() {}
	ListNode(int val) { this.val = val; }
	ListNode(int val, ListNode next) {
		this.val = val;
		this.next = next;
	}
}
