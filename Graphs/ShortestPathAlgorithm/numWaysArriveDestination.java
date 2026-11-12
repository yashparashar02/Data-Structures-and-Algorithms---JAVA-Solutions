package Graphs.ShortestPathAlgorithm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;

public class numWaysArriveDestination {
  static class Pair {
    long first; 
    int second;
    Pair(long first, int second) {
      this.first=first;
      this.second=second;
    }
  }
  static int numberWays(int n, int roads[][]) {
    ArrayList<ArrayList<Pair>> adj=new ArrayList<>();
    for(int i=0; i<n; i++)
      adj.add(new ArrayList<>());

    for(int road[]:roads) {
      int u=road[0], v=road[1], w=road[2];
      adj.get(u).add(new Pair(w, v));
      adj.get(v).add(new Pair(w, u));
    }
    int mod=(int)1e9 + 7;
    long dist[]=new long[n];
    int ways[]=new int[n];
    Arrays.fill(dist, Long.MAX_VALUE);
    dist[0]=0;
    ways[0]=1;

    PriorityQueue<Pair> pq=new PriorityQueue<>((x, y) -> Long.compare(x.first, y.first));
    pq.add(new Pair(0, 0));

    while(!pq.isEmpty()) {
      Pair cur=pq.poll();
      int node=cur.second;
      long dis=cur.first;

      if(dis > dist[node])
        continue;

      for(Pair it:adj.get(node)) {
        int adjNode=it.second;
        long newDist=dis + it.first;

        if(newDist < dist[adjNode]) {
          dist[adjNode] = newDist;
          ways[adjNode] = ways[node];
          pq.add(new Pair(newDist, adjNode));
        }
        else if(newDist == dist[adjNode])
          ways[adjNode] = (ways[adjNode] + ways[node]) % mod;
      }
    }
    return ways[n-1] % mod;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of Cities and Roads");
    int city=s.nextInt(), road=s.nextInt();

    int roads[][]=new int[road][3];
    System.out.println("Enter each Road as: City1 City2 travelTime");
    for(int i=0; i<road; i++) {
      roads[i][0]=s.nextInt();
      roads[i][1]=s.nextInt();
      roads[i][2]=s.nextInt();
    }
    System.out.println("Number of shortest paths from city 0 to city " + (city - 1) + ": "+numberWays(city, roads));
    s.close();
  }
}