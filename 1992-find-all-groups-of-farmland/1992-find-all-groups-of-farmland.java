class Solution {
    private int m;
    private int n;
    private int [][]directions = {{0,1}, {0,-1}, {1,0}, {-1,0}};

    private void dfs(int [][]land, int i, int j, int bounds []){
        land[i][j] = 0;

        bounds[0] = Math.max(bounds[0], i);
        bounds[1] = Math.max(bounds[1], j);

        for(int dir[] : directions){
            int i_idx = i + dir[0];
            int j_idx = j + dir[1];
            
            if(i_idx >= 0 && i_idx < m && j_idx >= 0 && j_idx < n && land[i_idx][j_idx] == 1){
                dfs(land, i_idx, j_idx, bounds);
            }
        }
    }

    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        List<List<Integer>> ans = new ArrayList<>();

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(land[i][j] == 1){
                    int r1 = i;
                    int c1 = j;
                               
                    // int r2 = -1;
                    // int c2 = -1;
                    //               r2, c2
                    int [] bounds = {-1, -1};

                    dfs(land, r1, c1, bounds);
                    ans.add(List.of(r1, c1, bounds[0], bounds[1]));
                }
            }
        }
        return ans.stream()
                    .map(row -> row.stream().mapToInt(Integer::intValue).toArray())
                    .toArray(int[][]::new);    
    }
}