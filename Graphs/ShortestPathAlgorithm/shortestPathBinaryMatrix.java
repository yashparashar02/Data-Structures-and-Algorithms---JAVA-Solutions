package Graphs.ShortestPathAlgorithm;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class shortestPathBinaryMatrix {
  static class Tuple {
    int first, second, third;
    Tuple(int first, int second, int third) {
      this.first=first;
      this.second=second;
      this.third=third;
    }
  }
  static int shortestPathBM(int grid[][], int src[], int dest[]) {
    if(src[0] == dest[0] && src[1] == dest[1])
      return 0;

    Queue<Tuple> q=new LinkedList<>();
    int m=grid.length, n=grid[0].length;
    int dist[][]=new int[m][n];
    for(int i=0; i<m; i++) {
      for(int j=0; j<n; j++)
        dist[i][j]=(int)1e9;
    }
    dist[src[0]][src[1]]=0;
    q.add(new Tuple(0, src[0], src[1]));
    int dr[]={-1, 0, 1, 0}, dc[]={0, 1, 0, -1};

    while(!q.isEmpty()) {
      Tuple it=q.peek();
      q.remove();
      int dis=it.first, r=it.second, c=it.third;
      for(int i=0; i<4; i++) {
        int newR=r+dr[i], newC=c+dc[i];
        if(newR >=0 && newR < m && newC >= 0 && newC < n && grid[newR][newC] == 1 && dis+1 < dist[newR][newC]) {
          dist[newR][newC]=1+dis;
          if(newR == dest[0] && newC == dest[1])
            return dis+1;
          q.add(new Tuple(1+dis, newR, newC));
        }
      }
    }
    return -1;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of rows");
    int row=s.nextInt(), r;
    System.out.println("Enter the number of columns");
    int col=s.nextInt(), c;

    int grid[][]=new int[row][col], i;
    System.out.println("Enter the grid (1 = open, 0 = blocked)");
    for(r=0; r<row; r++) {
      for(c=0; c<col; c++)
        grid[r][c]=s.nextInt();
    }
    System.out.println("Enter Source row and column");
    int src[]={s.nextInt(), s.nextInt()};
    System.out.println("Enter Destination row and column");
    int dest[]={s.nextInt(), s.nextInt()};

    System.out.println("Sortest Path Length is: "+shortestPathBM(grid, src, dest));
    s.close();
  }
}