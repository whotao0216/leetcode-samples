/**
 *
 * @author lyh
 * @implNote
 * @since 2025-11-03
 */
void main() {
	System.out.println(this.minCost("aaabbbabbbb", new int[]{3, 5, 10, 7, 5, 3, 5, 5, 4, 8, 1}));
}

public int minCost(String colors, int[] neededTime) {
	char cachedColor = colors.charAt(0);
	int cachedMaxTime = neededTime[0];
	int res = 0;
	for (int i = 1; i < colors.length(); i++) {
		char c = colors.charAt(i);
		if (c == cachedColor) {
			int min = Math.min(cachedMaxTime, neededTime[i]);
			res += min;
			if (min == cachedMaxTime) {
				cachedMaxTime = neededTime[i];
			}
		} else {
			cachedColor = c;
			cachedMaxTime = neededTime[i];
		}
	}
	return res;
}