package Graphs.Hard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class shortestPathUndirected {
  static int[] shortestPath(int edges[][], int m, int n, int src) {
    ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
    for(int i=0; i<n; i++)
      adj.add(new ArrayList<>());

    for(int i=0; i<n; i++) {
      adj.get(edges[i][0]).add(edges[i][1]);
      adj.get(edges[i][1]).add(edges[i][0]);
    }
    int dist[]=new int[n], i;
    for(i=0; i<n; i++)
      dist[i]=(int)1e9;

    dist[src]=0;
    Queue<Integer> q=new LinkedList<>();
    q.add(src);
    while(!q.isEmpty()) {
      int node=q.peek();
      q.remove();
      for(int it:adj.get(node)) {
        if(dist[node] + 1 < dist[it]) {
          dist[it]=1+dist[node];
          q.add(it);
        }
      }
    }
    for(i=0; i<n; i++) {
      if(dist[i] == 1e9)
        dist[i]=-1;
    }

    return dist;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of vertices");
    int n=s.nextInt();
    System.out.println("Enter the number of edges");
    int m=s.nextInt();

    int edges[][]=new int[m][2], i;
    System.out.println("Enter each edge as: from to ");
    for(i=0; i<m; i++) {
      edges[i][0] = s.nextInt(); 
      edges[i][1] = s.nextInt();
    }
    System.out.println("Enter the Source");
    int src=s.nextInt();

    int result[]=shortestPath(edges, m, n, src);
    System.out.println("Shortest Distance from source "+src+" is: "+Arrays.toString(result));
    s.close();
  }
}