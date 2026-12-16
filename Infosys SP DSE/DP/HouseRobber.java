
import java.util.Arrays;

public class HouseRobber {
  public static int HouseRob(int[] nums){
    int[] dp=new int[nums.length+1];
    Arrays.fill(dp, -1); 
    return maxvalue(0,nums,dp);
  }
  public static int maxvalue(int i,int[] nums,int[] dp){
    if(i>=nums.length)
      return  0;
    if(dp[i]!=-1)
      return dp[i];
    dp[i]=Math.max(nums[i]+maxvalue(i+2, nums, dp),maxvalue(i+1, nums, dp));
    return dp[i];
  }
  public static void main(String[] args) {
    int ans=HouseRob(new int[]{1,2,3,1});//4
    // int ans=HouseRob(new int[]{2,7,9,3,1});//12
    // int ans=HouseRob(new int[]{2,1,1,2});//12
    System.out.println("ans: "+ans);
     
  }
}
