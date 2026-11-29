package Graphs.HardII;

import java.util.HashSet;
import java.util.Scanner;

public class makingLargeIsland {
  static class DisjointSet {
    int[] parent, size;

    DisjointSet(int n) {
      parent=new int[n];
      size=new int[n];
      for(int i=0; i<n; i++) {
        parent[i]=i;
        size[i]=1;
      }
    }

    int findUPar(int node) {
      if(parent[node] == node)
        return node;

      return parent[node] = findUPar(parent[node]);
    }

    void unionBySize(int u, int v) {
      int pu=findUPar(u), pv=findUPar(v);

      if(pu == pv) 
        return;
      
      if(size[pu] < size[pv]) {
        parent[pu]=pv;
        size[pv]+=size[pu];
      } 
      else {
        parent[pv]=pu;
        size[pu]+=size[pv];
      }
    }
  }

  static boolean isValid(int r, int c, int rows, int cols) {
    return r >= 0 && r < rows && c >= 0 && c < cols;
  }

  static int largestIsland(int grid[][]) {
    int m=grid.length, n=grid[0].length;
    DisjointSet ds=new DisjointSet(m*n);
    int dr[]={-1, 0, 1, 0}, dc[]={0, -1, 0, 1};

    for(int row=0; row<m; row++) {
      for(int col=0; col<n; col++) {
        if(grid[row][col] == 0)
          continue;

        for(int index=0; index<4; index++) {
          int newR=row+dr[index], newC=col+dc[index];

          if(isValid(newR, newC, m, n) && grid[newR][newC] == 1) {
            int nodeNo=row*n+col, adjNodeNo=newR*n+newC;
            ds.unionBySize(nodeNo, adjNodeNo);
          }
        }
      }
    }
    int mx=0;
    for(int row=0; row<m; row++) {
      for(int col=0; col<n; col++) {
        if(grid[row][col] == 1)
          continue;

        HashSet<Integer> comp=new HashSet<>();

        for(int index=0; index<4; index++) {
          int newR=row+dr[index], newC=col+dc[index];

          if(isValid(newR, newC, m, n)) {
            if(grid[newR][newC] == 1)
              comp.add(ds.findUPar(newR*n+newC));
          }
        }
        int sizeTotal=0;
        for(Integer parents:comp)
          sizeTotal+=ds.size[parents];

        mx=Math.max(mx, sizeTotal+1);
      }
    }
    for(int cellNo=0; cellNo<n*n; cellNo++)
      mx=Math.max(mx, ds.size[ds.findUPar(cellNo)]);

    return mx;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of rows and columns for the Grid");
    int m=s.nextInt(), n=s.nextInt();

    int grid[][]=new int[m][n];
    System.out.println("Enter "+m*n+" number of Grid Elements");
    for(int i=0; i<m; i++) {
      for(int j=0; j<n; j++) 
        grid[i][j]=s.nextInt();
    }

    System.out.println("The Largest Island found is: "+largestIsland(grid));
    s.close();
  }
}