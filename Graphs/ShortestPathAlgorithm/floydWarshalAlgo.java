package Graphs.ShortestPathAlgorithm;

import java.util.Arrays;
import java.util.Scanner;

public class floydWarshalAlgo {
  static int floyd(int edges[][], int n, int src, int dst) {
    int dist[][]=new int[n+1][n+1];
    for(int i=1; i<=n; i++) {
      Arrays.fill(dist[i], (int)1e9);
      dist[i][i] = 0;
    }

    for(int edge[] : edges) {
      int u=edge[0], v=edge[1], w=edge[2];
      dist[u][v] = Math.min(dist[u][v], w);
    }

    for(int k=1; k<=n; k++) {
      for(int i=1; i<=n; i++) {
        for(int j=1; j<=n; j++) {
          if(dist[i][k] != (int)1e9 && dist[k][j] != (int)1e9 && dist[i][k] + dist[k][j] < dist[i][j])
            dist[i][j] = dist[i][k] + dist[k][j];
        }
      }
    }
    return dist[src][dst] == (int)1e9 ? (int)1e9 : dist[src][dst];
  }
  public static void main(String arr[]) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of vertex and edge for the graph");
    int v=s.nextInt(), e=s.nextInt();

    int edges[][]=new int[e][3];
    System.out.println("Enter each directed edge as: from to with weight");
    for(int i=0; i<e; i++) {
      edges[i][0]=s.nextInt();
      edges[i][1]=s.nextInt();
      edges[i][2] = s.nextInt();
    }

    System.out.println("Enter the Source");
    int src=s.nextInt();
    System.out.println("Enter the Destination");
    int dst=s.nextInt();

    System.out.println("The Length of the Shortest Path using Floyd Warshall is: "+floyd(edges, v, src, dst));
    s.close();
  }
}