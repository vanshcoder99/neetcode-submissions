class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        int cnt = 0;
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 0){
                    cnt++;
                    q.offer(new int[]{i,j,0});
                }
            }
        }
        if(cnt == 0) return;
        int inf = 2147483647;
        int[] delrow = {-1,0,1,0};
        int[] delcol = {0,1,0,-1};
        while(!q.isEmpty()){
            int[] arr = q.poll();
            int r = arr[0], c = arr[1], k = arr[2];
            for(int i=0;i<4;i++){
                int nr = r + delrow[i];
                int nc = c + delcol[i];
                if(nr>=0 && nc>=0 && nc<m && nr<n && grid[nr][nc] == inf){
                    grid[nr][nc] = k+1;
                    q.offer(new int[]{nr,nc,k+1});
                }
            }
        }
    }
}
