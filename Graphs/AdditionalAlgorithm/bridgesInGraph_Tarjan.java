package Graphs.AdditionalAlgorithm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class bridgesInGraph_Tarjan {
  private static int timer=1;

  static List<List<Integer>> findBridges(int edges[][], int v, int e) {
    List<List<Integer>> adj=new ArrayList<>();
    for(int i=0; i<v; i++)
      adj.add(new ArrayList<>());

    for(int it[]:edges) {
      int u=it[0], w=it[1];
      adj.get(u).add(w);
      adj.get(w).add(u);
    }
    int tin[]=new int[v], low[]=new int[v];
    boolean vis[]=new boolean[v];

    List<List<Integer>> bridges=new ArrayList<>();
    
    for(int i=0; i<v; i++) {
      if(!vis[i])
        dfs(i, -1, vis, adj, tin, low, bridges);
    }
    return bridges;
  }

  private static void dfs(int node, int parent, boolean vis[], List<List<Integer>> adj, int tin[], int low[], List<List<Integer>> bridges) {
    vis[node]=true;
    tin[node]=low[node]=timer++;

    for(int it:adj.get(node)) {
      if(it == parent)
        continue;

      if(!vis[it]) {
        dfs(it, node, vis, adj, tin, low, bridges);

        low[node]=Math.min(low[node], low[it]);

        if(low[it] > tin[node])
          bridges.add(Arrays.asList(node, it));
      }
      else low[node]=Math.min(low[node], tin[it]);
    }
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    s.close();
  }
}