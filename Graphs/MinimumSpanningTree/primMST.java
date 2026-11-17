package Graphs.MinimumSpanningTree;

import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Scanner;

public class primMST {
  static class Pair {
    int node, distance;
    Pair(int node, int distance) {
      this.node=node;
      this.distance=distance;
    }
  }
  static int prim(int edges[][], int n) {
    if(n == 0)
      return 0;

    ArrayList<ArrayList<Pair>> adj=new ArrayList<>();
		for(int i=0; i<n; i++)
			adj.add(new ArrayList<>());

		for(int edge[]:edges) {
			int u=edge[0], v=edge[1], wt=edge[2];
			adj.get(u).add(new Pair(v, wt));
      adj.get(v).add(new Pair(u, wt));
		}

		PriorityQueue<Pair> pq=new PriorityQueue<>((a, b) -> Integer.compare(a.distance, b.distance));
		boolean vis[]=new boolean[n];

		pq.add(new Pair(0, 0));
		int sum=0, visCnt=0;
		while(!pq.isEmpty()) {
			Pair current=pq.poll();
      int node=current.node;

			if(vis[node])
				continue;

			vis[node]=true;
      visCnt++;
			sum+=current.distance;

			for(Pair neighbor:adj.get(node)) {
				if(!vis[neighbor.node])
					pq.add(new Pair(neighbor.node, neighbor.distance));
			}
		}
		return visCnt == n ? sum : -1;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of vertices and edges");
    int n=s.nextInt();
    int m=s.nextInt();

    int edges[][]=new int[m][3];
    System.out.println("Enter each undirected edge as: from to weight");
    for(int i=0; i<m; i++) {
      edges[i][0]=s.nextInt() - 1;
      edges[i][1]=s.nextInt() - 1;
      edges[i][2]=s.nextInt();
    }

    int result=prim(edges, n);
    if(result == -1) 
      System.out.println("The graph is disconnected; it has no MST.");

    else System.out.println("MST total weight: " + result);
    s.close();
  }
}