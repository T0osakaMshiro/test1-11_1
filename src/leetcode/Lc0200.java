package leetcode;

import java.util.ArrayDeque;
import java.util.Queue;

public class Lc0200 {
    public int numIslands(char[][] grid) {


        Queue<int[]> q = new ArrayDeque<>();
        int count =0;

        int x = grid.length;
        int y = grid[0].length;
        for (int i = 0;i< x;i++){
            for (int j = 0;j < y;j++){
                if(grid[i][j]=='1'){
                    grid[i][j]='0';
                    q.offer(new int[]{i,j});
                    searchIsland(q,grid);
                    count++;
                }
            }
        }
        return count;
    }

    public static void searchIsland(Queue<int[]> q,char[][] grid){  //队列广搜
        while(!q.isEmpty()){
            int x = q.peek()[0];
            int y = q.peek()[1];

            if(x+1<grid.length&&grid[x+1][y]=='1'){//右
                q.offer(new int[]{x+1,y});
                grid[x+1][y]='0';}
            if(y+1<grid[0].length&&grid[x][y+1]=='1'){//下
                q.offer(new int[]{x,y+1});
                grid[x][y+1]='0';}
            if(x-1>=0&&grid[x-1][y]=='1'){//左
                q.offer(new int[]{x-1,y});
                grid[x-1][y]='0';}
            if(y-1>=0&&grid[x][y-1]=='1'){//上
                q.offer(new int[]{x,y-1});
                grid[x][y-1]='0';}
            //一个点判断完就删掉
            q.poll();
        }
    }

}
