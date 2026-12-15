
import java.util.Arrays;

public class Tribonnaci {

    // public static int tribonacci(int n) {
    //     int[] dp = new int[n + 1];
    //     Arrays.fill(dp, -1);
    //     return fibo(n, dp);
    // }

    // public static int fibo(int n, int[] dp) {
    //     if (n <= 1) {
    //         return n;
    //     }
    //     if (n == 2) {
    //         return 1;
    //     }
    //     if (dp[n] != -1) {
    //         return dp[n];
    //     }
    //     dp[n] = fibo(n - 1, dp) + fibo(n - 2, dp) + fibo(n - 3, dp);
    //     return dp[n];
    // }

    // 
    // LET"S REVISE
    public static int tribonacci(int n){
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return trifib(dp,n);
    }
    public static int trifib(int[] dp,int n){
        if(n<=1)
            return n;
        if(n==2)
            return 1;
        if(dp[n]!=-1)
            return  dp[n];
        dp[n]=trifib(dp, n-1)+trifib(dp, n-2)+trifib(dp, n-3);
        return dp[n];

    }

    public static void main(String[] args) {

        // int ans = tribonacci(4);//4
        int ans = tribonacci(25);//4
        System.out.println("ans: " + ans);
    }
}





// Exactly! This problem looks a little confusing because of how the recurrence is written, but once you understand the sequence, it's straightforward.

// The important observation is that **Tribonacci is Fibonacci with one additional previous value.**

// Let's make short, reusable notes.

// # **N-th Tribonacci Number – DP (Memoization)**

// LeetCode #1137 · Easy

// ## **1. Problem understanding**

// The problem gives us three initial values:

// - `T(0) = 0`
// - `T(1) = 1`
// - `T(2) = 1`

// Every next number is the sum of the previous three numbers.

// \\[ T(n) = T(n-1) + T(n-2) + T(n-3) \\]

// **Examples:**

// | Input    | Output  | Explanation      |
// | -------- | ------- | ---------------- |
// | `n = 3`  | 2       | 0 + 1 + 1        |
// | `n = 4`  | 4       | 1 + 1 + 2        |
// | `n = 5`  | 7       | 1 + 2 + 4        |
// | `n = 6`  | 13      | 2 + 4 + 7        |
// | `n = 25` | 1389537 | Tribonacci value |

// ## **2. Memoization approach (Your solution)**

// Your implementation is correct!

// ```
// class Solution {
//     public int tribonacci(int n) {
//         int[] dp = new int[n + 1];
//         Arrays.fill(dp, -1);

//         return fibo(n, dp);
//     }

//     public static int fibo(int n, int[] dp) {

//         if (n <= 1)
//             return n;

//         if (n == 2)
//             return 1;

//         if (dp[n] != -1)
//             return dp[n];

//         dp[n] = fibo(n - 1, dp)
//               + fibo(n - 2, dp)
//               + fibo(n - 3, dp);

//         return dp[n];
//     }
// }
// ```

// ## **3. Dry run – n = 4**

// Initial values:

// ```
// T(0) = 0
// T(1) = 1
// T(2) = 1
// ```

// Now calculate:

// ```
// T(3) = T(2) + T(1) + T(0)
//      = 1 + 1 + 0
//      = 2

// T(4) = T(3) + T(2) + T(1)
//      = 2 + 1 + 1
//      = 4
// ```

// **DP array after calculation**

// **0**

// dp[0]

// **1**

// dp[1]

// **1**

// dp[2]

// **2**

// dp[3]

// **4**

// dp[4]

// # **Answer = 4**

// Remember, the base cases return directly, so `dp[0]`, `dp[1]` and `dp[2]` aren't actually stored in your implementation.

// ## **4. Important observations**

// - This problem is similar to Fibonacci.
// - Fibonacci uses the previous 2 values.
// - Tribonacci uses the previous 3 values.
// - We use `n + 1` array size because we access indexes from `0` to `n`.
// - Memoization prevents repeated calculations.

// **Complexity:**

// - Time: \\(O(n)\\)
// - Space: \\(O(n)\\) — DP array and recursion stack.

// ## **5. Reusable learning**

// # N-th Tribonacci Number – DP

// ## Understanding

// Tribonacci is similar to Fibonacci, but instead of adding the previous 2 numbers, we add the previous 3 numbers.

// ### Given base cases

// - T(0) = 0
// - T(1) = 1
// - T(2) = 1

// ### Formula

// `T(n) = T(n-1) + T(n-2) + T(n-3)`

// ### Memoization

// - Create a DP array of size `n + 1`.
// - Initialize it with `-1` to identify uncalculated states.
// - Handle base cases.
// - If `dp[n] != -1`, return the stored result.
// - Otherwise, calculate, store and return `dp[n]`.

// ### Pattern identification

// When a problem defines the current number using the previous few numbers, think about a recurrence relation.

// - Fibonacci: Previous 2 values.
// - Tribonacci: Previous 3 values.

// ### Complexity

// Time: O(n)\
// Space: O(n) including recursion stack.

// ### **One small challenge before the next problem**

// You've now solved Fibonacci-style problems using memoization.

// Try this question next: **Min Cost Climbing Stairs (#746)**.

// It's a little different because instead of counting the number of ways, we'll calculate the minimum cost. This will help you understand that DP is not limited to Fibonacci-like sequences.

// [Open Min Cost Climbing Stairs](https://leetcode.com/problems/min-cost-climbing-stairs/?utm_source=chatgpt.com)