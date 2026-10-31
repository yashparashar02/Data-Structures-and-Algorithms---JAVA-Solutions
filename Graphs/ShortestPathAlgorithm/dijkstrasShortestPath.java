package Graphs.ShortestPathAlgorithm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class dijkstrasShortestPath {
  static class Pair {
    int distance, node;
    Pair(int distance, int node) {
      this.distance = distance;
      this.node = node;
    }
  }

  static List<Integer> dijkstra(int edge[][], int vertices, int edges,int source) {
    ArrayList<ArrayList<int[]>> adj=new ArrayList<>();
    for(int i=0; i<vertices; i++)
      adj.add(new ArrayList<>());

    for(int i=0; i<edges; i++) {
      int u=edge[i][0], v=edge[i][1], w=edge[i][2];
      adj.get(u).add(new int[]{v, w});
      adj.get(v).add(new int[]{u, w});
    }

    PriorityQueue<Pair> pq=new PriorityQueue<>((x, y) -> Integer.compare(x.distance, y.distance));

    int dist[]=new int[vertices];
    Arrays.fill(dist, (int) 1e9);
    dist[source]=0;
    pq.add(new Pair(0, source));

    while(!pq.isEmpty()) {
      Pair current=pq.poll();
      int dis=current.distance;
      int node=current.node;

      if(dis != dist[node]) 
        continue;

      for(int[] neighbor:adj.get(node)) {
        int adjNode=neighbor[0], edgeWeight=neighbor[1];

        if(dis + edgeWeight < dist[adjNode]) {
          dist[adjNode]=dis + edgeWeight;
          pq.add(new Pair(dist[adjNode], adjNode));
        }
      }
    }
    List<Integer> result=new ArrayList<>();
    for(int d:dist)
      result.add(d);
    
    return result;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of Vertices");
    int v=s.nextInt();
    System.out.println("Enter the number of Edges");
    int e=s.nextInt();

    int edges[][]=new int[e][3], i;
    System.out.println("Enter each undirected edge as: from to with weight");
    for(i=0; i<e; i++) {
      edges[i][0]=s.nextInt();
      edges[i][1]=s.nextInt();
      edges[i][2] = s.nextInt();
    }
    
    System.out.println("Enter the Source");
    int src=s.nextInt();

    System.out.println("The Shortest Dijkstra's path is: ");
    List<Integer> result=dijkstra(edges, v, e, src);
    for(int res:result)
      System.out.print(res+" ");

    s.close();
  }
}