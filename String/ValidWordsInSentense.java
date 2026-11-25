import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ValidWordsInSentense {

  public static int ValidWords(String str){
    String[] words=str.split(" ");
    System.out.println("words: "+Arrays.toString(words));
    int valWords=0;
    HashSet<String> h=new HashSet<>(Set.of(",",".","!"));
    for (String word: words){
      for (int i = 0; i < word.length(); i++) {
        boolean hypenOccured=false;
        char character=word.charAt(i);
        if(character==' ' && word.length()<2)
          break;
        if(character==' ')
          continue;
        if(Character.isDigit(character))
          break;
        
        if(hypenOccured)
            break;
        if(!hypenOccured &&character=='-' && (i==0 || word.length()<2))
          break;
        if(!hypenOccured && character=='-' && i>0 && i<word.length()-1 &&!(Character.isAlphabetic(word.charAt(i-1)) && Character.isAlphabetic(word.charAt(i+1))))
          break;
        if(!hypenOccured && character=='-')
          hypenOccured=true;
        if(h.contains(character) && i!=word.length()-1)
          break;

        if(i==word.length()-1)
          valWords++; 

        System.out.println("for i: "+i+" word: "+word+" valWords: "+valWords);
      }
    }
    return valWords;
  }

      public static void main(String[] args) {
    // int ans=ValidWords("cat and  dog");//3
    int ans=ValidWords("!this  1-s b8d!");//3
    System.out.println("Ans: "+ans);
    
  }
  
}
