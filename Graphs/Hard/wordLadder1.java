package Graphs.Hard;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

class Pair1 {
  String first;
  int second;

  Pair1(String first, int second) {
    this.first=first;
    this.second=second;
  }
}

public class wordLadder1 {
  static int wordLadder(String beginWord, String endWord, List<String> wordList) {
    Queue<Pair1> q=new LinkedList<Pair1>();
    q.add(new Pair1(beginWord, 1));

    Set<String> st=new HashSet<String>();
    int len=wordList.size(), i;
    for(i=0; i<len; i++)
      st.add(wordList.get(i));

    st.remove(beginWord);
    while(!q.isEmpty()) {
      String word=q.peek().first;
      int steps=q.peek().second;
      q.remove();

      if(word.equals(endWord) == true)
        return steps;

      for(i=0; i<word.length(); i++) {
        for(char ch='a'; ch<='z'; ch++) {
          char replacedCharArray[]=word.toCharArray();
          replacedCharArray[i]=ch;
          String replacedWord=new String(replacedCharArray);

          if(st.contains(replacedWord) == true) {
            st.remove(replacedWord);
            q.add(new Pair1(replacedWord, steps+1));
          }
        }
      }
    }
    return 0;
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter the Begin Word");
    String bW=s.nextLine();
    System.out.println("Enter the End Word");
    String eW=s.nextLine();

    System.out.println("Enter the number of Words");
    int n=s.nextInt(), i;

    List<String> wL=new ArrayList<>();
    System.out.println("Enter "+n+" words");
    for(i=0; i<=n; i++)
      wL.add(s.nextLine());

    System.out.println("Word Ladder Length is: "+wordLadder(bW, eW, wL));
    s.close();
  }
}