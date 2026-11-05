package Graphs.ShortestPathAlgorithm;

import java.util.PriorityQueue;
import java.util.Scanner;

public class pathMinEffort {
  static class Tuple1 {
    int distance, row, col;
    Tuple1(int distance, int row, int col) {
      this.distance=distance;
      this.row=row;
      this.col=col;
    }
  }
  static int minPathEffort(int heights[][]) {
    PriorityQueue<Tuple1> pq=new PriorityQueue<>((x, y) -> x.distance - y.distance);
    int m=heights.length, n=heights[0].length;
    int dist[][]=new int[m][n];
    for(int i=0; i<m; i++) {
      for(int j=0; j<n; j++)
        dist[i][j]=(int)1e9;
    }
    dist[0][0]=0;
    pq.add(new Tuple1(0, 0, 0));
    int dr[]={-1, 0, 1, 0}, dc[]={0, 1, 0, -1};

    while(!pq.isEmpty()) {
      Tuple1 it=pq.peek();
      pq.remove();
      int diff=it.distance, row=it.row, col=it.col;

      if(row == m-1 && col == n-1)
        return diff;

      for(int i=0; i<4; i++) {
        int newR=row+dr[i], newC=col+dc[i];
        if(newR >= 0 && newR < m && newC >= 0 && newC < n) {
          int newEffort=Math.max(Math.abs(heights[row][col] - heights[newR][newC]), diff);
          if(newEffort < dist[newR][newC]) {
            dist[newR][newC] = newEffort;
            pq.add(new Tuple1(newEffort, newR, newC));
          }
        }
      }
    }
    return 0;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of rows");
    int row=s.nextInt();
    System.out.println("Enter the number of columns");
    int col=s.nextInt();

    int heights[][]=new int[row][col];
    System.out.println("Enter the height values");
    for(int r=0; r<row; r++) {
      for (int c=0; c<col; c++)
        heights[r][c] = s.nextInt();
    }

    System.out.println("Minimum Effort Path is: "+minPathEffort(heights));
    s.close();
  }
}