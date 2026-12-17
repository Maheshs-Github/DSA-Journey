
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
        // int ans = ClimbStairs(7);//21
        int ans = ClimbStairs(4);//5
        System.out.println("ans: " + ans);
    }

}




// Let's make concise notes that you can reuse for other DP problems too.

// # **Climbing Stairs – DP (Memoization)**

// ## **1. Problem understanding**

// You have `n` stairs. You can climb either 1 or 2 steps at a time.

// Find the total number of distinct ways to reach the top.

// **Examples:**

// | Input   | Output | Explanation                 |
// | ------- | ------ | --------------------------- |
// | `n = 1` | 1      | `[1]`                       |
// | `n = 2` | 2      | `[1,1]`, `[2]`              |
// | `n = 3` | 3      | `[1,1,1]`, `[1,2]`, `[2,1]` |
// | `n = 4` | 5      | Five possible sequences     |
// | `n = 5` | 8      | Eight possible sequences    |

// **Observation:** This follows the Fibonacci pattern.

// \\[ f(n) = f(n-1) + f(n-2) \\]

// Why? We can reach step `n` from either step `n-1` or step `n-2`.

// ## **2. Memoization approach (Top-Down DP)**

// ```
// public static int ClimbStairs(int steps) {
//     int[] dp = new int[steps + 1];
//     Arrays.fill(dp, -1);

//     return stairs(steps, dp);
// }

// public static int stairs(int steps, int[] dp) {

//     if (steps <= 2) {
//         return steps;
//     }

//     if (dp[steps] != -1)
//         return dp[steps];

//     dp[steps] = stairs(steps - 1, dp)
//               + stairs(steps - 2, dp);

//     return dp[steps];
// }
// ```

// ## **3. Understanding the DP array**

// **Why&#x20;**`new int[steps + 1]`**?**

// Because we want to access indexes from `1` to `steps`.

// For example, if `steps = 5`:

// ```
// int[] dp = new int[6];
// ```

// Indexes:

// `[0, 1, 2, 3, 4, 5]`

// We use `dp[1]` through `dp[5]`. Index `0` is unused in this implementation.

// **Why initialize with&#x20;**`-1`**?**

// To identify whether an answer has already been calculated.

// - `-1` → Not calculated.
// - Any other value → Already calculated.

// ## **4. Your question: How do we get the answer for step 4 or 5?**

// Let's dry-run `steps = 4`.

// Initially:

// `dp = [-1, -1, -1, -1, -1]`

// Our base cases:

// - `stairs(1)` returns `1`.
// - `stairs(2)` returns `2`.

// Now:

// \\[ stairs(3) = stairs(2) + stairs(1) = 2+1=3 \\]

// We store:

// `dp[3] = 3`

// Next:

// \\[ stairs(4) = stairs(3) + stairs(2) = 3+2=5 \\]

// We store:

// `dp[4] = 5`

// **Final DP array**

// **-1**

// dp[0]

// **-1**

// dp[1]

// **-1**

// dp[2]

// **3**

// dp[3]

// **5**

// dp[4]

// # **Answer = 5**

// **Now, why do we return&#x20;**`dp[steps]`**?**

// Because `dp[steps]` stores the final answer for the original problem.

// For `steps = 4`:

// ```
// return stairs(4, dp);
// ```

// Eventually, `stairs(4)` calculates and returns `dp[4]`, which is `5`.

// One important detail: Base cases return directly, so `dp[1]` and `dp[2]` aren't actually populated in this implementation.

// ## **5. Reusable DP pattern – Memoization**

// For future problems, remember this general structure:

// ```
// public static int solve(int n) {
//     int[] dp = new int[n + 1];
//     Arrays.fill(dp, -1);

//     return helper(n, dp);
// }

// public static int helper(int n, int[] dp) {

//     // 1. Base case

//     // 2. Already calculated?
//     if (dp[n] != -1)
//         return dp[n];

//     // 3. Calculate and store
//     dp[n] = /* recursive calculation */;

//     // 4. Return stored answer
//     return dp[n];
// }
// ```

// ## **6. Complexity**

// - Time: \\(O(n)\\) — each state is calculated at most once.
// - Space: \\(O(n)\\) — DP array + recursion stack.

// **Key takeaway:** Climbing Stairs is Fibonacci-style DP. The important new concept isn't the formula; it's learning to store and reuse previously calculated answers.

// Next, we'll try a problem where the transition is slightly different from Fibonacci, so you can learn how to identify the DP formula yourself.












// We don't directly calculate the final answer. We define smaller problems using base cases, and recursively build the answer from those smaller results.

// And you've noticed another important difference between Climbing Stairs and House Robber: the direction in which we define the problem.

// Let's make reusable notes.
// 1. Climbing Stairs – Fibonacci-style DP
// Problem: Find the number of distinct ways to climb n stairs when we can take either 1 or 2 steps.
// Understanding the logic
// We know the answers for smaller problems:
// Steps	Number of ways
// 1	1
// 2	2
// 3	3
// 4	5
// 5	8
// We build bigger answers using smaller answers.

// For example:
// \[
// ways(3) = ways(2) + ways(1) = 2+1=3
// \]

// \[
// ways(4) = ways(3) + ways(2) = 3+2=5
// \]

// Recursion direction
// n → Base cases → Build answer
// Start
// stairs(4)

// stairs(3) + stairs(2)

// stairs(2) + stairs(1)
// Base cases
// 2 + 1

// Build back: stairs(3) = 3 → stairs(4) = 5

// DP state and transition
// - dp[i] = number of ways to reach exactly step i.
// - Base cases: ways(1) = 1, ways(2) = 2.
// - Transition:
// \[
// dp[i] = dp[i-1] + dp[i-2]
// \]

// - Direction: Start from n, recursively go towards smaller values, then build answers while returning.
// Pattern identification
// When a problem asks for the number of ways to reach a position, check:
// - Can we reach the current position through multiple previous positions?
// - Can we add the number of ways from those positions?
// If yes, it may be a counting DP problem.