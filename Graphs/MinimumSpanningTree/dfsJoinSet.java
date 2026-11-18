package Graphs.MinimumSpanningTree;

import java.util.Scanner;

public class dfsJoinSet {
  private int[] rank;
  private int[] parent;

  public dfsJoinSet(int n) {
    rank=new int[n];
    parent=new int[n];

    for(int i=0; i<n; i++) 
      parent[i]=i;
  }

  public int findUPar(int node) {
    if(node != parent[node])
      parent[node]=findUPar(parent[node]);

    return parent[node];
  }

  public void unionByRank(int u, int v) {
    int rootU=findUPar(u);
    int rootV=findUPar(v);

    if(rootU == rootV)
      return;

    if(rank[rootU] < rank[rootV])
      parent[rootU] = rootV;

    else if(rank[rootV] < rank[rootU])
      parent[rootV] = rootU;

    else {
      parent[rootV] = rootU;
      rank[rootU]++;
    }
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of elements and operations");
    int n=s.nextInt(), q=s.nextInt();

    dfsJoinSet dsu = new dfsJoinSet(n);

    System.out.println("Enter each operation as: type u v");
    System.out.println("Use type 1 to union, or type 2 to check connectivity");

    for(int i=0; i<q; i++) {
      int type=s.nextInt(), u = s.nextInt(), v = s.nextInt();

      if(type == 1)
        dsu.unionByRank(u, v);
      
      else if (type == 2) {
        if (dsu.findUPar(u) == dsu.findUPar(v))
          System.out.println("Connected");
        else 
          System.out.println("Not connected");
      } 
      else
        System.out.println("Unknown operation type: " + type);
    }
    s.close();
  }
}