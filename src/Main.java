/**
 *
 * @author lyh
 * @implNote
 * @since 2025-10-10
 */
//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。


void main() {
	
	Node<Integer> node2 = new Node<>(2, null, null);
	Node<Integer> node3 = new Node<>(3, null, null);
	Node<Integer> node1 = new Node<>(1, null, node3);
	
	
	Node<Integer> root = new Node<>(0, node1, node2);
	
	//this.preOrder(root);
	
	//List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
	//System.out.println(binarySearch(list, 9));
	
	/*List<Integer> list = new ArrayList<>(1000);
	Random random = new Random();
	
	for (int i = 0; i < 100000; i++) {
		list.add(random.nextInt());
	}
	
	Collections.shuffle(list);
	List<Integer> copy = new ArrayList<>(List.copyOf(list));
	//System.out.println("qs before:" + list);
	long start = System.currentTimeMillis();
	quickSort(list, 0, list.size() - 1);
	long end = System.currentTimeMillis();
	System.out.println("qs after:" + (end - start) + "ms");
	//System.out.println("qs after" + list);
	
	start = System.currentTimeMillis();
	Collections.sort(copy);
	end = System.currentTimeMillis();
	System.out.println("sort after:" + (end - start) + "ms");
	
	
	List<Integer> sumThreeList = new ArrayList<>(List.of(2, -3, 0, -2, -5, -5, -4, 1, 2, -2, 2, 0, 2, -4, 5, 5, -10));
	System.out.println(sum3(sumThreeList));*/
	
	
	/*ListNode res = addTwoNumbers(new ListNode(2, new ListNode(4, new ListNode(3, null))), new ListNode(5, new ListNode(6, new ListNode(7, null))));
	while (res != null) {
		System.out.println(res.val);
		res = res.next;
	}
	System.out.println(this.claimStairs(5));*/
	
	//System.out.println(this.finalValueAfterOperations(new String[]{"--X", "X++", "X++"}));
	//System.out.println(this.findWordsContaining(new String[]{"leet", "code"}, 'e'));
	//System.out.println(this.longestPalindrome(new String[]{"lc", "cl", "gg"}));
	//this.merge(new int[]{1, 2, 3, 0, 0, 0}, 3, new int[]{2, 5, 6}, 3);
	//System.out.println(this.removeElement(new int[]{3, 2, 2, 3}, 3));
	
	//semaphoreTest();
	System.out.println(this.nextBeautifulNumber(2));
}

public int nextBeautifulNumber(int n) {
	for (int i = n; i <= 999999999; i++) {
		char[] charArray = String.valueOf(i).toCharArray();
		Map<String, Integer> map = new HashMap<>();
		for (char c : charArray) {
			map.merge(c + "", 1, Integer::sum);
		}
		boolean flag = true;
		for (Map.Entry<String, Integer> entry : map.entrySet()) {
			flag = entry.getKey().equals(entry.getValue() + "") & flag;
		}
		if (flag && i > n) {
			return i;
		}
	}
	return -1;
}

public void semaphoreTest() {
	Semaphore semaphore = new Semaphore(2);
	try {
		System.out.println("availablePermits:" + semaphore.availablePermits() + ",semaphore.tryAcquire(3,1, TimeUnit.SECONDS):" + semaphore.tryAcquire(3, 1, TimeUnit.SECONDS));
		semaphore.release();
		System.out.println("availablePermits:" + semaphore.availablePermits() + ",semaphore.tryAcquire(3,1, TimeUnit.SECONDS):" + semaphore.tryAcquire(3, 1, TimeUnit.SECONDS));
	} catch (Exception e) {
	
	}
}

public int removeElement(int[] nums, int val) {
	List<Integer> list = new ArrayList<>();
	for (int num : nums) {
		if (num != val) {
			list.add(num);
		}
	}
	nums = list.stream().mapToInt(Integer::intValue).toArray();
	return nums.length;
}

public void merge(int[] nums1, int m, int[] nums2, int n) {
	
	System.out.print("[");
	int idx1 = 0;
	int idx2 = 0;
	for (int i = 0; i < m + n; i++) {
		int p1 = Integer.MAX_VALUE;
		int p2 = Integer.MAX_VALUE;
		if (idx1 < m) {
			p1 = nums1[idx1];
		}
		if (idx2 < n) {
			p2 = nums2[idx2];
		}
		if (p1 > p2)
			idx2++;
		else
			idx1++;
		
		if (i != m + n - 1)
			System.out.print(Math.min(p1, p2) + ",");
		else
			System.out.print(Math.min(p1, p2));
		
	}
	System.out.println("]");
}

public <T> void preOrder(Node<T> node) {
	
	if (node == null) return;
	System.out.print(node.data + " ");
	preOrder(node.getLeft());
	preOrder(node.getRight());
	
}

public <T> void preOrderStack(Node<T> node) {
	if (node == null) return;
	Stack<Node<T>> stack = new Stack<>();
	stack.push(node);
	while (!stack.isEmpty()) {
		node = stack.pop();
		System.out.print(node.data + " ");
		if (node.getRight() != null) stack.push(node.getRight());
		if (node.getLeft() != null) stack.push(node.getLeft());
	}
}

public <T> void postOrder(Node<T> node) {
	if (node == null) return;
	postOrder(node.getLeft());
	postOrder(node.getRight());
	System.out.println(node.data + " ");
}

public <T> void inOrder(Node<T> node) {
	if (node == null) return;
	inOrder(node.getLeft());
	System.out.print(node.data + " ");
	inOrder(node.getRight());
}

public <T> void levelOrder(Node<T> node) {
	if (node == null) return;
	Queue<Node<T>> queue = new LinkedList<>();
	queue.add(node);
	while (!queue.isEmpty()) {
		Node<T> tNode = queue.poll();
		queue.remove(tNode);
		System.out.print(tNode.data + " ");
		if (tNode.getLeft() != null) {
			queue.add(tNode.getLeft());
		}
		if (tNode.getRight() != null) {
			queue.add(tNode.getRight());
		}
	}
}

public Integer binarySearch(List<Integer> list, Integer target) {
	
	int left = 0;
	int right = list.size() - 1;
	while (left <= right) {
		int mid = (right - left) / 2 + left;
		if (target < list.get(mid)) right = mid - 1;
		if (target > list.get(mid)) {
			left = mid + 1;
		}
		if (target.equals(list.get(mid))) {
			return mid;
		}
	}
	return -1;
}

public void quickSort(List<Integer> list, int low, int high) {
	
	if (low >= high) return;
	int pivot = list.get((low + high) / 2);
	int left = low;
	int right = high;
	while (left <= right) {
		while (pivot < list.get(right)) {
			right--;
		}
		while (pivot > list.get(left)) {
			left++;
		}
		if (left <= right) Collections.swap(list, left++, right--);
	}
	quickSort(list, low, right);
	quickSort(list, left, high);
}

List<List<Integer>> sumThree(List<Integer> list) {
	
	Collections.sort(list);
	List<List<Integer>> result = new ArrayList<>();
	for (int i = 0; i < list.size(); i++) {
		Integer indexVal = list.get(i);
		int left = 0;
		if (i < list.size() - 1)
			left = i + 1;
		int right = list.size() - 1;
		if (right == i) right--;
		int res = list.get(left) + list.get(right) + indexVal;
		if (res == 0) {
			result.add(new ArrayList<>(List.of(indexVal, list.get(left), list.get(right))));
		}
		while (res != 0) {
			if (left <= right) {
				if (left == i) left++;
				if (right == i) right--;
				if (res < 0) {
					left++;
				} else if (right > 0) {
					right--;
				} else {
					break;
				}
				res = list.get(left) + list.get(right) + indexVal;
				if (res == 0) {
					if (i != left && i != right && left != right) {
						result.add(new ArrayList<>(List.of(indexVal, list.get(left), list.get(right))));
					}
				}
			} else {
				break;
			}
		}
		
	}
	// 后处理：去重和排序
	// 每个三元组内部排序
	return result.stream()
	             .peek(Collections::sort)
	             .distinct() // 去重
	             .collect(Collectors.toList());
}

public List<List<Integer>> sum3(List<Integer> list) {
	Collections.sort(list);
	List<List<Integer>> result = new ArrayList<>();
	if (list.stream().allMatch(p -> p == 0)) {
		result.add(List.of(0, 0, 0));
	}
	for (int i = 0; i < list.size() - 1; i++) {
		
		int left = i + 1;
		int right = list.size() - 1;
		
		while (left < right) {
			int sum = list.get(i) + list.get(left) + list.get(right);
			
			if (sum == 0) {
				// 找到有效三元组
				result.add(Arrays.asList(list.get(i), list.get(left), list.get(right)));
				// 移动指针继续搜索
				left++;
				right--;
			} else if (sum < 0) {
				left++; // 和太小，左指针右移
			} else {
				right--; // 和太大，右指针左移
			}
		}
	}
	
	return result.stream().peek(Collections::sort).distinct().collect(Collectors.toList());
}


public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
	
	List<Integer> list1 = new ArrayList<>();
	List<Integer> list2 = new ArrayList<>();
	List<Integer> result = new ArrayList<>();
	int carry = 0;
	while (l1 != null) {
		list1.add(l1.val);
		l1 = l1.next;
	}
	while (l2 != null) {
		list2.add(l2.val);
		l2 = l2.next;
	}
	int len = Math.max(list1.size(), list2.size());
	for (int i = 0; i < len || carry != 0; i++) {
		int num1 = 0;
		if (i < list1.size())
			num1 = list1.get(i);
		int num2 = 0;
		if (i < list2.size())
			num2 = list2.get(i);
		int sum = num1 + num2 + carry;
		carry = sum / 10;
		result.add(sum % 10);
	}
	
	ListNode head = null;
	ListNode current = null;
	
	for (Integer i : result) {
		if (head == null) {
			head = new ListNode(i);
			current = head;
		} else {
			current.next = new ListNode(i);
			current = current.next;
		}
	}
	
	return head;
}

public int claimStairs(int n) {
	int[] dp = new int[n + 1];
	if (n == 1) return 1;
	if (n == 2) return 2;
	if (n == 3) return 4;
	dp[1] = 1;
	dp[2] = 2;
	dp[3] = 4;
	for (int i = 4; i <= n; i++) {
		dp[i] = dp[i - 1] + dp[i - 2] + dp[i - 3];
	}
	return dp[n];
}

public int finalValueAfterOperations(String[] operations) {
	int result = 0;
	for (String operation : operations) {
		if (operation.matches(".*\\+.*"))
			result++;
		else if (operation.matches(".*-.*"))
			result--;
	}
	return result;
}

public List<Integer> findWordsContaining(String[] words, char x) {
	List<Integer> result = new ArrayList<>();
	for (int i = 0; i < words.length; i++) {
		if (words[i].contains("" + x)) {
			result.add(i);
		}
	}
	return result;
}

public int longestPalindrome(String[] words) {
	int result = 0;
	ArrayList<String> list = new ArrayList<>(Arrays.asList(words));
	Set<String> set = new HashSet<>();
	StringBuilder sb = new StringBuilder();
	boolean palindrome = true;
	for (String s : list) {
		if (palindrome && (s.charAt(0) == s.charAt(s.length() - 1))) {
			palindrome = false;
			result += 2;
		}
		if (set.contains(sb.append(s).reverse().toString())) {
			result += 4;
		}
		sb.delete(0, sb.length());
		set.add(s);
	}
	return result;
}