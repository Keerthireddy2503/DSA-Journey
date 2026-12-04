class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {
        int r = mat.length;
        int c = mat[0].length;
        int prefix[][] = new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                int sum = 0;
                int startrow = Math.max(0,i-k);
                int endrow = Math.min(r-1,i+k);
                int startcol = Math.max(0,j-k);
                int endcol = Math.min(c-1,j+k);
                for(int n = startrow;n<=endrow;n++){
                    for(int m = startcol;m<=endcol;m++){
                        sum+=mat[n][m];
                    }
                }
                prefix[i][j]=sum;
            }
        }
        return prefix;
    }
}