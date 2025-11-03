/**
 *
 * @author lyh
 * @implNote
 * @since 2025-10-31
 */

void main() {
	System.out.println(Arrays.toString(getSneakyNumbers(new int[]{0, 3, 2, 1, 3, 2})));
}

public int[] getSneakyNumbers(int[] nums) {
	List<Integer> list = new ArrayList<>();
	Set<Integer> set = new HashSet<>();
	for (int i : nums) {
		if (!set.add(i)) {
			list.add(i);
		}
	}
	return list.stream().mapToInt(Integer::intValue).toArray();
}