/**
 *
 * @author lyh
 * @implNote
 * @since 2025-11-02
 */
void main() {
	int[][] guards = new int[][]{{0, 0}, {1, 1}, {2, 3}};
	int[][] walls = new int[][]{{0, 1}, {2, 2}, {1, 4}};
	//int[][] guards = new int[][]{{1,5},{1,1},{1,6},{0,2}};
	//int[][] walls = new int[][]{{0, 6}, {0, 3}, {0, 5}};
	long start = System.currentTimeMillis();
	int x = this.countUnguarded(4, 6, guards, walls);
	System.out.println(x + " " + (System.currentTimeMillis() - start));
}

public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
	int[][] flags = new int[m][n];
	int res = 0;
	//将guard和wall标记
	for (int[] wall : walls) {
		flags[wall[0]][wall[1]] = 2;
	}
	for (int[] guard : guards) {
		int x = guard[0];
		int y = guard[1];
		flags[x][y] = 1;
		//向左
		for (int i = x - 1; i >= 0; i--) {
			if (flags[i][y] == 2) {
				break;
			}
			flags[i][y] = 1;
		}
		//向右
		for (int i = x + 1; i < m; i++) {
			if (flags[i][y] == 2) {
				break;
			}
			flags[i][y] = 1;
		}
		//向上
		for (int i = y - 1; i >= 0; i--) {
			if (flags[x][i] == 2) {
				break;
			}
			flags[x][i] = 1;
		}
		//向下
		for (int i = y + 1; i < n; i++) {
			if (flags[x][i] == 2) {
				break;
			}
			flags[x][i] = 1;
		}
	}
	
	
	for (int i = 0; i < m; i++) {
		for (int j = 0; j < n; j++) {
			if (flags[i][j] == 1 || flags[i][j] == 2) {
				res++;
			}
		}
	}
	return m * n - res;
}
