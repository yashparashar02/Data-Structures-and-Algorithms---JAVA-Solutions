package Graphs.HardII;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class mostStonesRemoved {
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
  static int removeStones(int stones[][]) {
    int n=stones.length, maxRow=0, maxCol=0;
    for(int i=0; i<n; i++) {
      maxRow=Math.max(maxRow, stones[i][0]);
      maxCol=Math.max(maxCol, stones[i][1]);
    }
    DisjointSet ds=new DisjointSet(maxRow+maxCol+2);
    HashMap<Integer, Integer> stoneNodes=new HashMap<>();
    for(int i=0; i<n; i++) {
      int nodeRow=stones[i][0], nodeCol=stones[i][1]+maxRow+1;
      ds.unionBySize(nodeRow, nodeCol);
      stoneNodes.put(nodeRow, 1);
      stoneNodes.put(nodeCol, 1);
    }
    int cnt=0;
    for(Map.Entry<Integer, Integer> it: stoneNodes.entrySet()) {
      if(ds.findUPar(it.getKey()) == it.getKey())
        cnt++;
    }
    return n-cnt;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of number of elements");
    int n=s.nextInt();

    int stones[][]=new int[n][2];
    System.out.println("Enter each stone as: row column");
    for(int i=0; i<n; i++) {
      stones[i][0]=s.nextInt();
      stones[i][1]=s.nextInt();
    }

    System.out.println("The Maximum Number of Stones Removed from the Array are: "+removeStones(stones));
    s.close();
  }
}