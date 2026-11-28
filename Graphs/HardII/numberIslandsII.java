package Graphs.HardII;

import java.util.Scanner;

public class numberIslandsII {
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

  static boolean isValid(int adjr, int adjc, int m, int n) {
    return adjr >= 0 && adjr < m && adjc >= 0 && adjc < n;
  }

  static int[] numberOfIslandsII(int m, int n, int queries[][], int q) {
    DisjointSet ds=new DisjointSet(n*m);
    int vis[][]=new int[m][n], cnt=0, ans[]=new int[q], len=queries.length;

    for(int i=0; i<len; i++) {
      int row=queries[i][0], col=queries[i][1];

      if(vis[row][col] == 1) {
        ans[i]=cnt;
        continue;
      }
      vis[row][col]=1;
      cnt++;

      int dr[]={-1, 0, 1, 0}, dc[]={0, 1, 0, -1};
      for(int index=0; index<4; index++) {
        int adjr=row+dr[index], adjc=col+dc[index];

        if(isValid(adjr, adjc, m, n)) {
          if(vis[adjr][adjc] == 1) {
            int nodeNo=row*n+col;
            int adjNodeNo=adjr*n+adjc;

            if(ds.findUPar(nodeNo) != ds.findUPar(adjNodeNo)) {
              cnt--;
              ds.unionBySize(nodeNo, adjNodeNo);
            }
          }
        }
      }
      ans[i]=cnt;
    }
    return ans;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of Rows, Columns and Queries simultaneously");
    int rows=s.nextInt(), cols=s.nextInt(), q=s.nextInt();

    int queries[][]=new int[q][2];
    System.out.println("Enter each Query as: row column (zero-based)");
    for(int i=0; i<q; i++) {
      queries[i][0]=s.nextInt();
      queries[i][1]=s.nextInt();
    }
    int result[]=numberOfIslandsII(rows, cols, queries, q);
    System.out.println("Island Counts After Each Query:");
    for(int count : result)
      System.out.print(count + " ");
    
    s.close();
  }
}