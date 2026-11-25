package Graphs.HardII;

import java.util.Scanner;

public class numOperationsNetworkConnected {
  static class DisjointSet {
    int parent[], rank[], size[];

    DisjointSet(int n) {
      parent=new int[n];
      rank=new int[n];
      size=new int[n];
      for(int i=0; i<n; i++) {
        parent[i]=i;
        rank[i]=0;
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

    void unionByRank(int u, int v) {
      int pu=findUPar(u), pv=findUPar(v);
      if(pu == pv) 
        return;

      if(rank[pu] < rank[pv])
        parent[pu]=pv;

      else if(rank[pu] > rank[pv]) 
        parent[pv] = pu;

      else {
        parent[pv]=pu;
        rank[pu]++;
      }
    }
  }
  static int networkConnected(int n, int connections[][]) {
    DisjointSet ds=new DisjointSet(n);
    int extras=0;

    for(int conn[]:connections) {
      int u=conn[0], v=conn[1];

      if(ds.findUPar(u) == ds.findUPar(v))
        extras++;
      
      else
        ds.unionBySize(u, v);
    }

    int components=0;
    for(int i=0; i<n; i++) {
      if(ds.findUPar(i) == i) 
        components++;
    }

    int needed=components-1;
    
    return extras >= needed ? needed : -1;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter number of Vertices and Edges");
    int v=s.nextInt(), e=s.nextInt();

    int connections[][]=new int[e][2];
    System.out.println("Enter each undirected edge as: u v");
    for(int i=0; i<e; i++) {
      connections[i][0]=s.nextInt();
      connections[i][1]=s.nextInt();
    }

    if(networkConnected(v, connections) == -1)
      System.out.println("There are no Networks to be Connected");

    else System.out.println("The Number of Operations Needed to Connect the Networks are: "+networkConnected(v, connections));

    s.close();
  }
}