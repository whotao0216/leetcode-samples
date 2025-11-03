/**
 *
 * @author lyh
 * @implNote
 * @since 2025-10-31
 */
void main() {
	System.out.println(Arrays.toString(this.singleNumber(new int[]{1, 2, 1, 3, 2, 5})));
}

public int[] singleNumber(int[] nums) {
	List<Integer> res = new ArrayList<>();
	Set<Integer> set = new HashSet<>();
	for (int num : nums) {
		if (!set.add(num)) {
			res.add(num);
		}
	}
	res.forEach(set::remove);
	return set.stream().mapToInt(Integer::intValue).toArray();
}
