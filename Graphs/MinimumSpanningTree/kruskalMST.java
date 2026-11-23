package Graphs.MinimumSpanningTree;

import java.util.Arrays;
import java.util.Scanner;

public class kruskalMST {
  static class Edge {
    int u, v, weight;
    Edge(int u, int v, int weight) {
      this.u=u;
      this.v=v;
      this.weight=weight;
    }
  }
  static class DSU {
    int parent[], size[];
    
    DSU(int n) {
      parent=new int[n+1];
      size=new int[n+1];

      for(int i=0; i<n; i++) {
        parent[i]=i;
        size[i]=1;
      }
    }
    int find(int node) {
      if(parent[node] == node)
        return node;

      return parent[node]=find(parent[node]);
    }

    boolean union(int u, int v) {
      int pu=find(u), pv=find(v);

      if(pu == pv)
        return false;

      if(size[pu] < size[pv]) {
        parent[pu]=pv;
        size[pv]+=size[pu];
      }
      else {
        parent[pv]=pu;
        size[pu]+=size[pv];
      }
      return true;
    }
  }
  public static int kruskal(int n,int edges[][]) {
    Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

    DSU dsu=new DSU(n);
    int mstWeight=0, edgeCount=0;

    for(int edge[]:edges) {
      int u=edge[0], v=edge[1], wt=edge[2];
      
      if(dsu.union(u, v)) {
        mstWeight+=wt;
        edgeCount++;

        if(edgeCount == n-1)
          break;
      }
    }
    return edgeCount == n-1 ? mstWeight : -1;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter number of Vertices and Edges");
    int v=s.nextInt(), e=s.nextInt();

    int edges[][]=new int[e][3];
    System.out.println("Enter each undirected edge as: u v weight");
    for(int i=0; i<e; i++) {
      edges[i][0]=s.nextInt();
      edges[i][1]=s.nextInt();
      edges[i][2]=s.nextInt();
    }
    int result=kruskal(v, edges);
    if(result == -1)
      System.out.println("The Graph is Disconnected; no MST exists.");
    else
      System.out.println("MST Total Weight is: "+result);

    s.close();
  }
}