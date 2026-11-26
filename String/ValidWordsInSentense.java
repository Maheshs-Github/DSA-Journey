import java.util.HashSet;
import java.util.Set;

public class ValidWordsInSentense {

  public static int ValidWords(String str){
//     String[] words=str.split(" ");
//     System.out.println("words: "+Arrays.toString(words));
//     int valWords=0;
//     HashSet<Character> h=new HashSet<>(Set.of(',','.','!'));
//     for (String word: words){
//       boolean hypenOccured=false;
//       boolean punctuationOccured=false;
//             boolean isValid=false;
//       if(word.isEmpty())
//         continue;
//       for (int i = 0; i < word.length(); i++) {
//         char character=word.charAt(i);
//         if(Character.isDigit(character))
//           {
//         isValid = false;
//         break;
//     }
        
//         if(hypenOccured && character=='-')
//             {
//         isValid = false;
//         break;
//     }
//         if(!hypenOccured &&character=='-' && (i==0 || word.length()<2)){
//           isValid = false;
// break;
//         }
//         if(!hypenOccured && character=='-' && i>0 && i<word.length()-1 &&!(Character.isAlphabetic(word.charAt(i-1)) && Character.isAlphabetic(word.charAt(i+1))))
//           {
//         isValid = false;
//         break;
//     }
//         if(!hypenOccured && character=='-'){
//           System.out.println("Hello");
//           hypenOccured=true;
//         }
// if(h.contains(character)) {
//     if(i != word.length()-1 || punctuationOccured) {
//         isValid = false;
//         break;
//     }
//     punctuationOccured = true;
// }


//         System.out.println("for i: "+i+" word: "+word+" valWords: "+valWords+" character: "+character+" hypenOccured: "+hypenOccured);
//       }
//       if(isValid)
//     valWords++;
//     }
//     return valWords;


// 
// 
// GPT improvised code , passed 244 test cases , last one did the 188 (above one)
    String[] words = str.split(" ");
        int valWords = 0;

        HashSet<Character> h = new HashSet<>(Set.of(',', '.', '!'));

        for (String word : words) {

            boolean hypenOccured = false;
            boolean isValid = true;

            if (word.isEmpty())
                continue;

            for (int i = 0; i < word.length(); i++) {

                char character = word.charAt(i);

                if (Character.isDigit(character)) {
                    isValid = false;
                    break;
                }

                if (hypenOccured && character == '-') {
                    isValid = false;
                    break;
                }

                if (character == '-' &&
                    (i == 0 || i == word.length()-1)) {
                    isValid = false;
                    break;
                }

                if (character == '-' &&
                    !(Character.isLowerCase(word.charAt(i-1)) &&
                      Character.isLowerCase(word.charAt(i+1)))) {
                    isValid = false;
                    break;
                }

                if (character == '-') {
                    hypenOccured = true;
                }

                    if (h.contains(character) && i != word.length()-1 ) {
                        isValid = false;
                        break;
                }
            }

            if (isValid)
                valWords++;
        }

        return valWords;
  }

      public static void main(String[] args) {
    // int ans=ValidWords("cat and  dog");//3
    // int ans=ValidWords("!this  1-s b8d!");//3
    // int ans=ValidWords("alice and  bob are playing stone-game10");//5
    int ans=ValidWords("a-b-c");//5
    System.out.println("Ans: "+ans);
    
  }
  
}
