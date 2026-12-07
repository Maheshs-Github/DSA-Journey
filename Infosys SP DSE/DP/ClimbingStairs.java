
import java.util.Arrays;


public class ClimbingStairs {


    public static int ClimbStairs(int steps) {
      int[] dp=new int[steps+1];
      Arrays.fill(dp, -1);
      return stairs(steps, dp);
    }
    public static int stairs(int steps,int[] dp){
        if (steps <= 2) {
            return steps;
        }
        if(dp[steps]!=-1)
          return dp[steps];

        dp[steps]=stairs(steps - 1,dp) + stairs(steps - 2,dp);
        return dp[steps];
    }

    public static void main(String[] args) {
        int ans = ClimbStairs(7);//13
        System.out.println("ans: " + ans);
    }

}
