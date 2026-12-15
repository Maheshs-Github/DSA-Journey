
import java.util.Arrays;

public class MinCost {
  public static int min(int[] cost){
    int[] dp=new int[cost.length+1];
    Arrays.fill(dp,-1);
            return Math.min(
            minCall(0, cost, dp),
            minCall(1, cost, dp)
        );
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

        // int ans = min(new int[] {1,100,1,1,1,100,1,1,100,1});//4
        int ans=min(new int[] {10,15,25});
        System.out.println("ans: " + ans);
    }
}



// Your understanding is **almost completely correct!** You've understood the main idea of memoization. Let me refine one small part.

// ### **1. Your understanding, step by step**

// 1. We can start climbing from either index `0` or index `1`.
// 2. From every position `i`, we have two choices:
//    - Move one step: `i + 1`
//    - Move two steps: `i + 2`
// 3. We recursively explore both choices and take the minimum cost using `Math.min()`.
// 4. When `i >= cost.length`, we've reached or crossed the top, so we return `0` because there is no additional cost.
// 5. We calculate the minimum cost for starting at index `0` and index `1`, then take the smaller result.
// 6. We store the calculated result for each index in `dp`. If that index has already been calculated, we reuse its value instead of calculating it again.

// ### **2. One important clarification**

// You said:

// > Before we go till i >= arr.length and from there we get the min of +1 and +2.

// The minimum is actually calculated while recursion returns back, not at the base case.

// For example, consider:

// ```
// int[] cost = {10, 15, 20};
// ```

// **How the recursion calculates the answer**

// Index 0

// **10 + min(15, 20) = 25**

// Choose index 1 or index 2

// Index 1

// **15 + min(20, 0) = 15**

// Choose index 2 or reach the top

// Index 2

// **20 + min(0, 0) = 20**

// Both choices reach the top

// **Final answer: min(25, 15) = 15**

// Notice that `minCall(0)` gives 25 and `minCall(1)` gives 15.

// ### **3. Notes to remember**

// **Min Cost Climbing Stairs – Memoization**

// - **State:** `dp[i]` = minimum cost required to reach the top starting from index `i`.
// - **Choices:** Move `i+1` or `i+2`.
// - **Transition:**

// \\[ dp[i] = cost[i] + \min(dp[i+1],dp[i+2]) \\]

// - **Base case:** `i >= cost.length` → return `0`.
// - **Memoization:** If `dp[i] != -1`, reuse the previously calculated answer.

// **Pattern identification:** When a problem asks for the minimum cost among multiple possible choices, explore the choices recursively and use `Math.min()` to select the optimal one. Store results to avoid repeated calculations.

// ### **4. Your code**

// Your implementation is correct.&#x20;

// Correct



// For your input `{10, 15, 25}`, the answer is `15`.

// **Complexity:**

// - Time: `O(n)` — each index is calculated only once.
// - Space: `O(n)` — DP array and recursion stack.

// One important thing to take away: **Recursion explores the choices; DP remembers the results.**