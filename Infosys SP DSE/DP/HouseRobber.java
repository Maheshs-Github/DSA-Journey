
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

// 2. House Robber – Maximum value DP
// Problem: Rob houses to get maximum money, but you cannot rob adjacent houses.

// Example:
// nums = {2, 7, 9, 3, 1};


// Understanding the logic
// At every index, we have two choices.

// Choice 1: Rob the current house
// - Collect nums[i].
// - Skip the next house.
// - Move to i+2.
// Choice 2: Skip the current house
// - Collect nothing from this house.
// - Move to i+1.
// We choose whichever gives us more money.
// \[
// dp[i] = \max(nums[i] + dp[i+2], dp[i+1])
// \]

// Recursion direction
// 0 → n (forward recursion)
// Start
// House 0
// Rob

// nums[i] + helper(i+2)


// Skip

// helper(i+1)



// Continue exploring both choices
// Base case
// i >= nums.length → 0

// Build back: compare rob vs skip at each index.

// DP state and transition
// - dp[i] = maximum money obtainable starting from house i until the end.
// - Base case: i >= nums.length → return 0.
// - Transition:
// \[
// dp[i] = \max(nums[i] + dp[i+2], dp[i+1])
// \]

// - Direction: Start at index 0, recursively explore towards the end, then calculate maximum values while returning.
// Pattern identification
// When a problem asks for the maximum or minimum value with multiple choices at each position:
// - Identify the available choices.
// - Write the recursive call for each choice.
// - Use Math.max() or Math.min() to select the better result.
// - Store the answer for each state.
// 3. Important comparison
// This is the distinction I want you to remember.
// Concept	Climbing Stairs	House Robber
// Goal	Count total ways	Maximize money
// DP state	Ways to reach step i	Best money from index i onwards
// Starting call	stairs(n)	rob(0)
// Recursion moves	n-1, n-2	i+1, i+2
// Base case	n <= 2	i >= length
// Base return	n	0
// Calculation	Addition	Maximum
// Build direction	n back to smaller indices	End back to index 0
// 4. The most important DP pattern to remember
// Every recursive DP problem: four important questions
// 1. What does my state represent?
   
//    Example: dp[i] stores what?
// 2. What are my choices?
   
//    Example: Move one or two steps? Rob or skip?
// 3. When should recursion stop?
   
//    Identify the base condition and what it should return.
// 4. How do I build the answer?
   
//    Add, maximize, minimize, or use another operation to combine recursive results.

// 5. One clarification about recursion direction
// Your observation is correct, but remember:
// - Climbing Stairs starts from n and moves towards smaller indices.
// - House Robber starts from 0 and moves towards larger indices.
// Both are top-down memoization.

// The important thing is not whether recursion goes forward or backward. It's what your recursive function represents and how its base cases and transitions build the answer.

// Also, when recursion returns, we calculate the current state's answer using the results of its smaller subproblems. This is often called building the answer while unwinding the recursion.

// My recommendation for your next DP problem: Before writing Java code, first write the state, choices, base case and recurrence on paper. If you can identify those four things, implementing memoization becomes much easier.