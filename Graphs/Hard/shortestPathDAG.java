package Graphs.Hard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

class Pair {
  int first, second;
  
  Pair(int first, int second) {
    this.first=first;
    this.second=second;
  }
}

public class shortestPathDAG {
  static int[] shortestPath(int edges[][], int m, int n) {
    ArrayList<ArrayList<Pair>> adj=new ArrayList<>();
    for(int i=0; i<n; i++) {
      ArrayList<Pair> temp=new ArrayList<Pair>();
      adj.add(temp);
    }
    for(int i=0; i<m; i++) {
      int u=edges[i][0], v=edges[i][1], wt=edges[i][2];
      adj.get(u).add(new Pair(v, wt));
    }
    int vis[]=new int[n], i;
    Stack<Integer> st=new Stack<>();
    for(i=0; i<n; i++) {
      if(vis[i] == 0)
        topoSort(i, adj, vis, st);
    }
    int dist[]=new int[n];
    for(i=0; i<n; i++) 
      dist[i]=(int)(1e9);

    dist[0]=0;
    while(!st.isEmpty()) {
      int node=st.peek();
      st.pop();

      for(i=0; i<adj.get(node).size(); i++) {
        int v=adj.get(node).get(i).first, wt=adj.get(node).get(i).second;
        if(dist[node]+wt<dist[v])
          dist[v]=wt+dist[node];
      }
    }
    for(i=0; i<n; i++) {
      if(dist[i] == (int)(1e9))
        dist[i]=-1;
    }
    return dist;
  }
  private static void topoSort(int node, ArrayList<ArrayList<Pair>> adj, int vis[], Stack<Integer> st) {
    vis[node]=1;
    for(int i=0; i<adj.get(node).size(); i++) {
      int v=adj.get(node).get(i).first;
      if(vis[v] == 0)
        topoSort(v, adj, vis, st);
    }
    st.add(node);
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of vertices");
    int n=s.nextInt();
    System.out.println("Enter the number of edges");
    int m=s.nextInt();

    int edges[][]=new int[m][3], i;
    System.out.println("Enter each edge as: from to weight");
    for(i=0; i<m; i++) {
      edges[i][0] = s.nextInt(); 
      edges[i][1] = s.nextInt();
      edges[i][2] = s.nextInt();
    }

    int distances[]=shortestPath(edges, m, n);
    System.out.println("Shortest distances from vertex 0: "+Arrays.toString(distances));
    s.close();
  }
}