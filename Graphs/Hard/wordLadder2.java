package Graphs.Hard;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

public class wordLadder2 {
  static List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
    Set<String> st=new HashSet<String>();
    for(int i=0; i<wordList.size(); i++)
      st.add(wordList.get(i));

    Queue<List<String>> q=new LinkedList<>();
    List<String> ls=new ArrayList<>();
    ls.add(beginWord);
    q.add(ls);
    List<String> used=new ArrayList<>();
    used.add(beginWord);
    int level=0;
    List<List<String>> ans=new ArrayList<>();
    while(!q.isEmpty()) {
      List<String> vec=q.peek();
      q.remove();
      if(vec.size() > level) {
        level++;
        for(String it:used)
          st.remove(it);
      }
      String word=vec.get(vec.size() - 1);
      if(word.equals(endWord)) {
        if(ans.size() == 0)
          ans.add(vec);

        else if(ans.get(0).size() == vec.size())
          ans.add(vec);
      }
      for(int i=0; i<word.length(); i++) {
        for(char c='a'; c<='z'; c++) {
          char replacedCharArray[]=word.toCharArray();
          replacedCharArray[i]=c;
          String replacedWord=new String(replacedCharArray);
          if(st.contains(replacedWord) == true) {
            vec.add(replacedWord);
            List<String> temp=new ArrayList<>(vec);
            q.add(temp);
            used.add(replacedWord);
            vec.remove(vec.size() - 1);
          }
        }
      }
    }
    return ans;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the Begin Word");
    String bW=s.nextLine();
    System.out.println("Enter the End Word");
    String eW=s.nextLine();

    System.out.println("Enter the number of Words");
    int n=Integer.parseInt(s.nextLine()), i;

    List<String> wL=new ArrayList<>();
    System.out.println("Enter "+n+" words");
    for(i=0; i<n; i++)
      wL.add(s.nextLine());

    List<List<String>> result=findLadders(bW, eW, wL);
    System.out.println("The Transformed Word Ladders are: ");
    for(List<String> ladder:result)
      System.out.println(ladder);
    s.close();
  }
}