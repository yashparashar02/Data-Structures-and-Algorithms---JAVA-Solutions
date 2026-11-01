package Graphs.ShortestPathAlgorithm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class shortestPath {
  static class Pair1 {
    int first, second;
    Pair1(int first, int second) {
      this.first=first;
      this.second=second;
    }
  }
  static List<Integer> pathShortest(int edges[][], int m, int n) {
    ArrayList<ArrayList<Pair1>> adj = new ArrayList<>();
    for(int i=0; i<=n; i++) 
      adj.add(new ArrayList<>());

    for(int i=0;i<m;i++) {
      adj.get(edges[i][0]).add(new Pair1(edges[i][1],edges[i][2]));
      adj.get(edges[i][1]).add(new Pair1(edges[i][0], edges[i][2]));
    }

    PriorityQueue<Pair1> pq = new PriorityQueue<>((x, y) -> x.first - y.first);
    int dist[]=new int[n+1], parent[]=new int[n+1];
    for(int i=1;i <= n;i++) {
      dist[i]=(int)(1e9);
      parent[i]=i;
    }

    dist[1]=0;
    pq.add(new Pair1(0,1));
    while(pq.size() != 0) {
      Pair1 it = pq.peek();
      int node = it.second;
      int dis = it.first;
      pq.remove();

      for(Pair1 iter:adj.get(node)) {
        int adjNode = iter.first;
        int edW = iter.second;
        if(dis + edW < dist[adjNode]) {
          dist[adjNode] = dis + edW;
          pq.add(new Pair1(dis + edW, adjNode));
          parent[adjNode] = node;
        }
      }
    }
    List<Integer> path = new ArrayList<>();
    if(dist[n] == 1e9) {
      path.add(-1);
      return path;
    }

    int node = n;
    while(parent[node] != node) {
      path.add(node);
      node = parent[node];
    }

    path.add(1);
    Collections.reverse(path);
    return path;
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

    System.out.println("The Shortest Path is: ");
    List<Integer> result=pathShortest(edges, e, v);
    for(int res:result)
      System.out.print(res+" ");

    s.close();
  }
}