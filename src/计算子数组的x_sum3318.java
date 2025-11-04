/**
 *
 * @author lyh
 * @implNote
 * @since 2025-11-04
 */
void main() {
	System.out.println(Arrays.toString(findXSum(new int[]{9,2,2}, 3, 3)));
}

public int[] findXSum(int[] nums, int k, int x) {
	int[] res = new int[nums.length - k + 1];
	for (int i = 0; i <= nums.length - k; i++) {
		TreeMap<Integer, Integer> map = new TreeMap<>();
		for (int j = i; j <= i + k - 1; j++) {
			map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);
		}
		List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
		list.sort((o1, o2) ->
		          {
			          if (Objects.equals(o2.getValue(), o1.getValue())) {
				          return o2.getKey() - o1.getKey();
			          }
			          return o2.getValue() - o1.getValue();
		          });
		Set<Integer> set = new HashSet<>();
		for (int j = 0; j < x && j< list.size(); j++) {
			set.add(list.get(j).getKey());
		}
		for (int j = i; j < i + k ; j++) {
			if (set.contains(nums[j]))
				res[i] = res[i] + nums[j];
		}
	}
	return res;
}