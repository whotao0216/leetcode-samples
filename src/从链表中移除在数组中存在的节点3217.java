/**
 *
 * @author lyh
 * @implNote
 * @since 2025-11-01
 */
void main() {
	//ListNode listNode = this.modifiedList(new int[]{1, 2, 3}, new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5))))));
	ListNode listNode = this.modifiedList(new int[]{1}, new ListNode(8));
	while (listNode != null) {
		System.out.println(listNode.val);
		listNode = listNode.next;
	}
}

public ListNode modifiedList(int[] nums, ListNode head) {
	HashMap<Integer, Integer> map = new HashMap<>();
	for (int num : nums) {
		map.put(num, num);
	}
	ListNode headNode = head;
	ListNode cur = head;
	ListNode next = head.next;
	while (next != null) {
		int val = next.val;
		if (map.get(val) != null) {
			cur.next = next.next;
		} else {
			cur = cur.next;
		}
		next = cur.next;
		if (next == null) {
			int curVal = cur.val;
			if (map.get(curVal) != null) {
				cur = null;
			}
		}
	}
	if (map.get(headNode.val) != null) {
		head = headNode.next;
	}
	return head;
}

static class ListNode {
	int val;
	ListNode next;
	
	ListNode() {}
	
	ListNode(int val) { this.val = val; }
	
	ListNode(int val, ListNode next) {
		this.val = val;
		this.next = next;
	}
}

