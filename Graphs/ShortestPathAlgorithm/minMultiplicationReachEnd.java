package Graphs.ShortestPathAlgorithm;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class minMultiplicationReachEnd {
  static class Pair {
		int first, second;
		Pair(int first, int second) {
			this.first=first;
			this.second=second;
		}
	}
	static int minMultiplications(int arr[], int start, int end) {
		final int MOD=100000;

		if(start == end)
			return 0;

		int dist[]=new int[MOD];
		Arrays.fill(dist, -1);

		Queue<Integer> q=new LinkedList<>();
		q.add(start % MOD);
		dist[start % MOD] = 0;

		while(!q.isEmpty()) {
			int cur=q.poll();

			for(int multiplier:arr) {
				int next=(cur * multiplier) % MOD;

				if(dist[next] == -1) {
					dist[next] = dist[cur]+1;
					if(next == end)
						return dist[next];
					q.add(next);
				}
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);

		System.out.println("Enter the number of elements for the Array");
		int n=s.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter "+n+" numbers for Multiplicationa Array");
		for(int i=0; i<n; i++)
			arr[i]=s.nextInt();

		System.out.println("Enter the Start Point");
		int start=s.nextInt();
		System.out.println("Enter the End Point");
		int end=s.nextInt();

		System.out.println("The Minimum Multiplication Required is: "+minMultiplications(arr, start, end));
		s.close();
	}
}