
import java.util.Arrays;

public class MinCost {
  public static int min(int[] cost){
    int[] dp=new int[cost.length+1];
    Arrays.fill(dp,-1);
    return  minCall(0,cost,dp);
  }
  public static int minCall(int i,int[] cost,int[] dp){
    if(i>=cost.length)
      return 0;
    if(dp[i]!=-1)
      return dp[i];
    dp[i]= cost[i]+Math.min((minCall(i+1,cost,dp)), (minCall(i+2,cost,dp)));
    return dp[i];
  }

      public static void main(String[] args) {

        int ans = min(new int[] {1,100,1,1,1,100,1,1,100,1});//4
        System.out.println("ans: " + ans);
    }

  
}
