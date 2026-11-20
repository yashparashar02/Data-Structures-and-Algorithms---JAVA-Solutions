package Graphs.ShortestPathAlgorithm;

import java.util.PriorityQueue;
import java.util.Scanner;

public class swimRisingWater {
  static int swimInRisisngWater(int grid[][], int n) {
    boolean vis[][]=new boolean[n][n];

    PriorityQueue<int[]> pq=new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
    pq.offer(new int[] {grid[0][0], 0, 0});

    int directions[][]={{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    while(!pq.isEmpty()) {
      int current[]=pq.poll();
      int time=current[0], row=current[1], col=current[2];

      if(vis[row][col])
        continue;

      vis[row][col]=true;

      if(row == n-1 && col == n-1)
        return time;

      for(int dir[]:directions) {
        int newR=row+dir[0], newC=col+dir[1];

        if(newR >= 0 && newR < n && newC >= 0 && newC < n && !vis[newR][newC]) {
          int newTime=Math.max(time, grid[newR][newC]);
          pq.offer(new int[] {newTime, newR, newC});
        }
      }
    }
    return -1;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the Grid size");
    int n=s.nextInt();

    int grid[][]=new int[n][n];
    System.out.println("Enter "+n*n+" Grid values");
    for(int row=0; row<n; row++) {
      for(int col=0; col<n; col++)
        grid[row][col]=s.nextInt();
    }

    System.out.println("Minimum Time to Swim in the Rising Water is: "+swimInRisisngWater(grid, n));
    s.close();
  }
}