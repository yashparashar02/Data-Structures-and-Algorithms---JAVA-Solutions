package Graphs.AdditionalAlgorithm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class stronglyConnectedComponets_Kosaraju {
  private static void dfs(int node, int vis[], ArrayList<ArrayList<Integer>> adj, Stack<Integer> st) {
		vis[node]=1;
		for(int it:adj.get(node)) {
			if(vis[it] == 0)
				dfs(it, vis, adj, st);
		}
		st.push(node);
	}
	private static void dfs3(int node, int vis[], ArrayList<ArrayList<Integer>> adjT) {
		vis[node]=1;
		for(int it:adjT.get(node)) {
			if(vis[it] == 0)
				dfs3(it, vis, adjT);
		}
	}
  static int stronglyConnectedComponents(int v, ArrayList<ArrayList<Integer>> adj) {
    int vis[]=new int[v];
    Stack<Integer> st = new Stack<>();

    for(int i=0; i<v; i++) {
      if(vis[i] == 0)
        dfs(i, vis, adj, st);
    }
    ArrayList<ArrayList<Integer>> adjT = new ArrayList<>();
    for(int i=0; i<v; i++)
      adjT.add(new ArrayList<>());

    for(int i=0; i<v; i++) {
      for(int neighbor : adj.get(i))
        adjT.get(neighbor).add(i);
    }
    Arrays.fill(vis, 0);
    int scc=0;

    while(!st.isEmpty()) {
      int node=st.pop();
      if(vis[node] == 0) {
        scc++;
        dfs3(node, vis, adjT);
      }
    }
    return scc;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of vertices and directed edges");
    int v=s.nextInt();
    int e=s.nextInt();

    ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
    for(int i=0; i<v; i++)
      adj.add(new ArrayList<>());

    System.out.println("Enter each directed edge as: from to");
    for(int i=0; i<e; i++) {
      int from=s.nextInt();
      int to=s.nextInt();
      adj.get(from).add(to);
    }

    System.out.println("Number of strongly connected components: "+stronglyConnectedComponents(v, adj));
    s.close();
  }
}