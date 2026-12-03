public class LongestReaCharReaplce {
  public static int LongestCharReplace(String str,int k){
    int[] freq=new int[26];
    int maxFreq=0,left=0,maxLen=0;
    for(int right=0;right<str.length();right++){
      int index=str.charAt(right)-'A';
      freq[index]++;

      if(freq[index]>maxFreq)
        maxFreq=freq[index];

      while((right-left+1) - maxFreq >k){
        freq[str.charAt(left)-'A']--;
        left++;
      }
            if(right-left+1>maxLen)
        maxLen=right-left+1;
    }
    return maxLen;

  }
  public static void main(String[] args) {
          int ans=LongestCharReplace("ABAB",2);//4
    System.out.println("ans: "+ans);
  }
  
}
