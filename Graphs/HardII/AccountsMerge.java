package Graphs.HardII;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AccountsMerge {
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
        parent[pu] = pv;
        size[pv] += size[pu];
      } 
      
      else {
        parent[pv] = pu;
        size[pu] += size[pv];
      }
    }
  }
  static List<List<String>> accountsMerge(List<List<String>> accounts) {
    int n=accounts.size();
    DisjointSet ds=new DisjointSet(n);

    HashMap<String, Integer> mapMailNode = new HashMap<>();
    for(int i=0; i<n; i++) {
      for(int j=1; j<accounts.get(i).size(); j++) {
        String mail=accounts.get(i).get(j);

        if(mapMailNode.containsKey(mail) == false)
          mapMailNode.put(mail, i);

        else ds.unionBySize(i, mapMailNode.get(mail));
      }
    }
    List<List<String>> mergedMail = new ArrayList<>();
    for(int i=0; i<n; i++) 
      mergedMail.add(new ArrayList<>());

    for(Map.Entry<String, Integer> it:mapMailNode.entrySet()) {
      String mail=it.getKey();
      int node=ds.findUPar(it.getValue());
      mergedMail.get(node).add(mail);
    }
    List<List<String>> ans=new ArrayList<>();
    for(int i=0; i<n; i++) {
      if(mergedMail.get(i).size() == 0)
        continue;

      Collections.sort(mergedMail.get(i));
      List<String> temp=new ArrayList<>();
      temp.add(accounts.get(i).get(0));
      for(String it:mergedMail.get(i))
        temp.add(it);

      ans.add(temp);
    }
    return ans;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the number of Accounts");
    int n=Integer.parseInt(s.nextLine().trim());

    List<List<String>> accounts = new ArrayList<>();

    for(int i=0; i<n; i++) {
      System.out.println("Enter Account Name");
      String name=s.nextLine();

      System.out.println("Enter the number of Emails");
      int emailCount = Integer.parseInt(s.nextLine().trim());

      List<String> account = new ArrayList<>();
      account.add(name);

      System.out.println("Enter "+emailCount+" Email Addresses");
      for(int j=0; j<emailCount; j++)
        account.add(s.nextLine().trim());

      accounts.add(account);
    }

    List<List<String>> result = accountsMerge(accounts);
    System.out.println("Merged accounts:");
    for (List<String> account:result) {
      System.out.println(account);
    }

    s.close();
  }
}