package Graphs.ShortestPathAlgorithm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class networkDelayTime {
  static int networkDelay(int times[][], int n, int k) {
    List<List<int[]>> adj=new ArrayList<>();
    for(int i=0; i<=n; i++) 
      adj.add(new ArrayList<>());

    for(int edge[]:times) {
      int u=edge[0], v=edge[1], wt=edge[2];
      adj.get(u).add(new int[]{v, wt});
    }

    int dist[]=new int[n+1];
    Arrays.fill(dist, (int)1e9);
    dist[k]=0;

    PriorityQueue<int[]> pq=new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
    pq.offer(new int[]{0, k});

    while(!pq.isEmpty()) {
      int current[]=pq.poll();
      int distance=current[0], node=current[1];

      if(distance > dist[node])
        continue;

      for(int neighbor[]:adj.get(node)) {
        int adjNode=neighbor[0], weight=neighbor[1];
        int newDist=distance+weight;

        if(newDist < dist[adjNode]) {
          dist[adjNode]=newDist;
          pq.offer(new int[]{newDist, adjNode});
        }
      }
    }
    int maxTime=0;
    for(int i=1; i<=n; i++) {
        if(dist[i] == (int)1e9)
          return -1;

        maxTime=Math.max(maxTime, dist[i]);
    }
    return maxTime;
  }
  public static void main(String arr[]) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of vertex and edge for the graph");
    int v=s.nextInt(), e=s.nextInt();

    int times[][]=new int[e][3];
    System.out.println("Enter each Network directed edge as: from to with weight");
    for(int i=0; i<e; i++) {
      times[i][0]=s.nextInt();
      times[i][1]=s.nextInt();
      times[i][2] = s.nextInt();
    }
    System.out.println("Enter the Source Network Node");
    int k=s.nextInt();

    System.out.println("The Network Delay Time is: "+networkDelay(times, v, k));
    s.close();
  }
}