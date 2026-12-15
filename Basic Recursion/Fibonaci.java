
import java.util.Arrays;

// import java.util.Arrays;

public class Fibonaci {

  // Let's see with Array
  // public int[] fibSeries(int n){
  //   int[] a=new int[n+1];
  //   a[0]=0;
  //   a[1]=1;
  //   for(int i=2;i<=n;i++){
  //     a[i]=a[i-2]+a[i-1];
  //   }
  //   return a;

  // 
  // LET"S REVISE 
  //   int[] a=new int[n];
  //   a[0]=0;
  //   a[1]=1;
  //   for(int i=2;i<n;i++){
  //     a[i]=a[i-1]+a[i-2];
  //   }
  //   return a;
  // }

  // Let's see without using Array 
  // public void fibSeries(int n){
  //   int no1=0;
  //   int no2=1;
  //   for(int i=2;i<=n+1;i++){
  //     System.out.println("no1: "+no1+" no2: "+no2);
  //     int temp=no2;
  //     no2=no1+no2;
  //     no1=temp;
  //   }

  // 
  // LET"S REVISE
    // int no1=0,no2=1;
    // for(int i=2;i<n;i++){
    //   System.out.print(no1+" "+no2+" ");
    //   int temp=no2;
    //   no2=no1+no2;
    //   no1=temp;
    // }

    // 
    // Let's Revise fibonnaci with recursion 
    // public int fibSeries(int no){
    //   if(no<=1)
    //     return  no;
    //   return fibSeries(no-1)+fibSeries(no-2);

    // }

    // with recursion + DP
    public int fibSeries(int no){
      int[] dp=new int[no+1];
      Arrays.fill(dp, -1);
      return fib(no,dp);
    }
    public static int fib(int no,int[] dp){
      if(no<=1)
        return  no;
      if(dp[no]!=-1)
        return  dp[no];
      dp[no]=fib(no-1,dp)+fib(no-2,dp);
      return  dp[no];
    }

  // }
  public static void main(String[] args) {
    Fibonaci f=new Fibonaci();
    int n=6;
    // int ans[]=new int[n+1];
    // int [] ans=f.fibSeries(n); //Ans: [0, 1, 1, 2, 3, 5, 8]
    // System.out.println("Ans: "+ Arrays.toString(ans));
    System.out.println(f.fibSeries(n));

    // f.fibSeries(n);
  }
}
