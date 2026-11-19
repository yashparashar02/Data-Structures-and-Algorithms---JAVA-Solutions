package Graphs.MinimumSpanningTree;

import java.util.Scanner;

public class disjointSetSize {
  private int[] size;
  private int[] parent;

  public disjointSetSize(int n) {
    size=new int[n];
    parent=new int[n];

    for(int i=0; i<n; i++) {
      parent[i]=i;
      size[i]=1;
    }
  }
  public int findUPar(int node) {
    if(node != parent[node])
      parent[node]=findUPar(parent[node]);

    return parent[node];
  }

  public void unionBySize(int u, int v) {
    int rootU=findUPar(u), rootV=findUPar(v);

    if(rootU == rootV)
      return;

    if(size[rootU] < size[rootV]) {
      parent[rootU] = rootV;
      size[rootV] += size[rootU];
    }

    else {
      parent[rootV] = rootU;
      size[rootU] += size[rootV];
    }
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of elements and operations");
    int n=s.nextInt(), q=s.nextInt();

    disjointSetSize dsu = new disjointSetSize(n);

    System.out.println("Enter each operation as: type u v");
    System.out.println("Use type 1 to union, or type 2 to check connectivity");

    for(int i=0; i<q; i++) {
      int type=s.nextInt(), u=s.nextInt(), v=s.nextInt();

      if(type == 1)
        dsu.unionBySize(u, v);
      
      else if(type == 2) {
        if(dsu.findUPar(u) == dsu.findUPar(v))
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