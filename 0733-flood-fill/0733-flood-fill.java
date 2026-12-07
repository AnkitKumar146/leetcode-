class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int num=image[sr][sc];

        if(image[sr][sc] == color){
            return image;
        }
        dfs(image,sr,sc,color,num);
        return image;
        
    }
    public static void dfs(int[][] img,int i,int j,int color,int num){
        if(i<0 || j<0 || i>=img.length || j>=img[0].length || img[i][j]!=num){
            return;
        }
        img[i][j]=color;
        dfs(img,i+1,j,color,num);
        dfs(img,i-1,j,color,num);
        dfs(img,i,j-1,color,num);
        dfs(img,i,j+1,color,num);
    }
}