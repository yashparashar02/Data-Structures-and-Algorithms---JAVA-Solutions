package Graphs.ShortestPathAlgorithm;

import java.util.Arrays;
import java.util.Scanner;

public class bellmanFordAlgo {
  static int[] bellman(int n, int src, int edges[][]) {
    int dist[]=new int[n];
    Arrays.fill(dist, (int)1e8);

    dist[src]=0;

    for(int i=0; i<n-1; i++) {
      for(int[] it:edges) {
        int u=it[0], v=it[1], wt=it[2];

        if(dist[u] != (int) 1e8 && dist[u] + wt < dist[v])
          dist[v]=dist[u]+wt;
      }
    }
    return dist;
  }
  public static void main(String arr[]) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of vertices and edges");
    int n=s.nextInt(), m=s.nextInt();

    int edges[][]=new int[m][3];
    System.out.println("Enter the nodes from to with weights");
    for(int i=0; i<m; i++) {
      edges[i][0]=s.nextInt();
      edges[i][1]=s.nextInt();
      edges[i][2]=s.nextInt();
    }

    System.out.println("Enter the Source");
    int src=s.nextInt();

    int result[]=bellman(n, src, edges);
    System.out.println("The Shortest Distances are: "+Arrays.toString(result));
    s.close();
  }
}