package Graphs.HardII;

import java.util.HashSet;

public class makingLargeIsland {
  static class DisjointSet {
        int[] parent, size;

        DisjointSet(int n) {
            parent=new int[n];
            size=new int[n];
            for(int i=0; i<n; i++) {
                parent[i]=i;
                size[i]=1;
            }
        }

        int findUPar(int node) {
            if(parent[node] == node)
                return node;

            return parent[node] = findUPar(parent[node]);
        }

        void unionBySize(int u, int v) {
            int pu=findUPar(u), pv=findUPar(v);

            if(pu == pv) 
                return;
            
            if(size[pu] < size[pv]) {
                parent[pu]=pv;
                size[pv]+=size[pu];
            } 
            else {
                parent[pv]=pu;
                size[pu]+=size[pv];
            }
        }
    }

    static boolean isValid(int r, int c, int n) {
        return r >= 0 && r < n && c >= 0 && c < n;
    }

    static int largestIsland(int grid[][]) {
      int n=grid.length;
        DisjointSet ds=new DisjointSet(n*n);
        int dr[]={-1, 0, 1, 0}, dc[]={0, -1, 0, 1};

        for(int row=0; row<n; row++) {
            for(int col=0; col<n; col++) {
                if(grid[row][col] == 0)
                    continue;

                for(int index=0; index<4; index++) {
                    int newR=row+dr[index], newC=col+dc[index];

                    if(isValid(newR, newC, n) && grid[newR][newC] == 1) {
                        int nodeNo=row*n+col, adjNodeNo=newR*n+newC;
                        ds.unionBySize(nodeNo, adjNodeNo);
                    }
                }
            }
        }
        int mx=0;
        for(int row=0; row<n; row++) {
            for(int col=0; col<n; col++) {
                if(grid[row][col] == 1)
                    continue;

                HashSet<Integer> comp=new HashSet<>();

                for(int index=0; index<4; index++) {
                    int newR=row+dr[index], newC=col+dc[index];

                    if(isValid(newR, newC, n)) {
                        if(grid[newR][newC] == 1)
                            comp.add(ds.findUPar(newR*n+newC));
                    }
                }
                int sizeTotal=0;
                for(Integer parents:comp)
                    sizeTotal+=ds.size[parents];

                mx=Math.max(mx, sizeTotal+1);
            }
        }
        for(int cellNo=0; cellNo<n*n; cellNo++)
            mx=Math.max(mx, ds.size[ds.findUPar(cellNo)]);

        return mx;
    }
}
