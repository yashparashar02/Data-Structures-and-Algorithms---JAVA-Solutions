package Graphs.ShortestPathAlgorithm;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class cheapestFligthsKStops {
  static class Pair {
    int first, second;
    Pair(int first, int second) {
      this.first=first;
      this.second=second;
    }
  }
  static class Tuple {
    int first, second, third;
    Tuple(int first, int second, int third) {
      this.first=first;
      this.second=second;
      this.third=third;
    }
  }
  static int cheapestFlight(int flights[][], int n, int src, int dst, int k) {
    ArrayList<ArrayList<Pair>> adj=new ArrayList<>();
    for(int i=0; i<n; i++)
      adj.add(new ArrayList<>());

    int m=flights.length;
    for(int i=0; i<m; i++)
      adj.get(flights[i][0]).add(new Pair(flights[i][1], flights[i][2]));

    Queue<Tuple> q=new LinkedList<>();
    q.add(new Tuple(0, src, 0));
    int dist[]=new int[n];
    for(int i=0; i<n; i++)
      dist[i]=(int)1e9;
    
    dist[src]=0;
    while(!q.isEmpty()) {
      Tuple it=q.peek();
      q.remove();
      int stops=it.first, node=it.second, cost=it.third;

      if(stops > k)
        continue;

      for(Pair iter:adj.get(node)) {
        int adjNode=iter.first, edW=iter.second;

        if(cost + edW < dist[adjNode] && stops <= k) {
          dist[adjNode]=cost+edW;
          q.add(new Tuple(stops+1, adjNode, cost+edW));
        }
      }
    }
    if(dist[dst] == (int)(1e9))
      return -1;

    return dist[dst];
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of cities");
    int cities=s.nextInt();
    System.out.println("Enter the number of flights");
    int flight=s.nextInt();

    int flights[][]=new int[flight][3];
    System.out.println("Enter each flight as: from to price");
    for(int i=0; i<flight; i++) {
      flights[i][0]=s.nextInt()-1;
      flights[i][1]=s.nextInt()-1;
      flights[i][2]=s.nextInt();
    }

    System.out.println("Enter the Source");
    int src=s.nextInt()-1;
    System.out.println("Enter the Destination");
    int dest=s.nextInt()-1;
    System.out.println("Enter the Maximum Stops");
    int k=s.nextInt();

    System.out.println("Cheapest Flight Cost is: "+cheapestFlight(flights, cities, src, dest, k));
    s.close();
  }
}