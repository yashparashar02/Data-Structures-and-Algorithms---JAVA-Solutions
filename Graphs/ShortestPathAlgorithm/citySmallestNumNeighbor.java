package Graphs.ShortestPathAlgorithm;

import java.util.Arrays;
import java.util.Scanner;

public class citySmallestNumNeighbor {
  static int findCity(int edges[][], int n, int distanceThreshold) {
    int dist[][]=new int[n][n];
    for(int i=0; i<n; i++) {
      Arrays.fill(dist[i], (int)1e9);
      dist[i][i] = 0;
    }

    for(int edge[] : edges) {
      int u=edge[0], v=edge[1], wt=edge[2];
      dist[u][v] = Math.min(dist[u][v], wt);
      dist[v][u] = Math.min(dist[v][u], wt);
    }

    for(int k=0; k<n; k++) {
      for(int i=0; i<n; i++) {
        for(int j=0; j<n; j++) {
          if(dist[i][k] == (int)1e9 || dist[k][j] == (int)1e9)
            continue;

          dist[i][j]=Math.min(dist[i][j], dist[i][k]+dist[k][j]);
        }
      }
    }
    int cntCity=n, cityNo=-1;
    for(int city=0; city<n; city++) {
      int cnt=0;
      for(int adjCity=0; adjCity<n; adjCity++) {
        if(dist[city][adjCity] <= distanceThreshold)
          cnt++;
      }
      if(cnt <= cntCity) {
        cntCity=cnt;
        cityNo=city;
      }
    }
    return cityNo;
  }
  public static void main(String[] args) {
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

    System.out.println("Enter the Distance Threshold");
    int dt=s.nextInt();

    System.out.println("The City with Smallest Number of Neighbors is: "+findCity(edges, v, dt));
    s.close();
  }
}