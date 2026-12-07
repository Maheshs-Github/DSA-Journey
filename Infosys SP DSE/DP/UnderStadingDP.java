public class UnderStadingDP {
    public static int fibo(int n){
    if(n<=1)
      return n;
    return fibo(n-2)+fibo(n-1);

  }
  
    public static void main(String[] args) {
          // int ans=LongestCharReplace("ABAB",2);//4
          int ans=fibo(7);//13
    System.out.println("ans: "+ans);
  }
  
}
