
public class UnderStadingDP {
  // recursion approach , which gives the last no of fibonacci series , it literlly just gievs the sum of 1, if we dry run it 
    public static int fibo(int n){
    if(n<=1)
      return n;
    return fibo(n-2)+fibo(n-1);

  }

  // 
  // let see we can print the whole series with swaaping 
  //   public static void fibSeries(int n){
  //   int no1=0;
  //   int no2=1;
  //   for(int i=2;i<=n+1;i++){
  //     System.out.println("no1: "+no1+" no2: "+no2);
  //     int temp=no2;
  //     no2=no1+no2;
  //     no1=temp;
  //   }
  // }

  // 
  // with teh help of array 
  // public  static  int[] fibSeries(int n){
  //   if(n==0)
  //     return new int[]{0};
  //   if(n==1)
  //     return new int[]{0,1};
  //   int[] ans=new int[n];
  //   ans[0]=0;
  //   ans[1]=1;
  //   for(int i=2;i<n;i++){
  //     ans[i]=ans[i-1]+ans[i-2];
  //   }
  //   return  ans;
  // }
  
    public static void main(String[] args) {

          int ans=fibo(7);//13
    System.out.println("ans: "+ans);

    // fibSeries(7);
//     no1: 0 no2: 1
// no1: 1 no2: 1
// no1: 1 no2: 2
// no1: 2 no2: 3
// no1: 3 no2: 5
// no1: 5 no2: 8
// no1: 8 no2: 13

// with array approach
// int ans[]=fibSeries(7);
// System.out.println("ans: "+Arrays.toString(ans)); //ans: [0, 1, 1, 2, 3, 5, 8]

  }
  
}





// # **1. What is Dynamic Programming (DP)?**

// **Dynamic Programming is an algorithmic technique, not a data structure.**

// It is used to solve problems by:

// 1. Breaking a problem into smaller subproblems.
// 2. Solving those subproblems.
// 3. Storing their results.
// 4. Reusing stored results instead of calculating them repeatedly.

// We generally use arrays, 2D arrays or HashMaps to store these results.

// # **2. Understanding through Fibonacci**

// Fibonacci series:

// `0, 1, 1, 2, 3, 5, 8, 13, 21...`

// Rule:

// \\[ fib(n) = fib(n-1) + fib(n-2) \\]

// Let's compare your three approaches.

// ## **Approach 1: Recursion**

// ```
// public static int fibo(int n) {
//     if (n <= 1)
//         return n;

//     return fibo(n - 2) + fibo(n - 1);
// }
// ```

// **How it works:**

// - Calls itself with smaller values.
// - Stops when `n` becomes 0 or 1.
// - Adds the results returned by recursive calls.

// For example, `fibo(5)`:

// \\[ fib(5) = fib(4) + fib(3) \\]

// The problem is that the same values get calculated repeatedly.

// [Algorithms: Fibonacci Sequence](https://images.openai.com/static-rsc-4/fBul2VpjzNzLyYSmmq8K2Ic41oS0glymewHlMb3jWdwT1aX2hYGxv3YHDWZvbeAZn0h0I9Ucp6EweKuzmV05xzFGf_sURNxRVHBrOvdY_0ylw2NBJo3A7kikCfrSdUuPtBdx8VPorp1KG61aIWRaVzQRWl6bIO1Fnpb7JExbfOU?purpose=inline)

// [nullptr.org](https://nullptr.org/algorithms-fibonacci/?utm_source=chatgpt.com)

// - Time Complexity: \\(O(2^n)\\) approximately.
// - Space Complexity: \\(O(n)\\) recursion stack.

// ## **Approach 2: Iteration (Swapping)**

// This is your second approach.

// ```
// public static void fibSeries(int n) {
//     int no1 = 0;
//     int no2 = 1;

//     for (int i = 2; i <= n + 1; i++) {
//         System.out.println("no1: " + no1 + " no2: " + no2);

//         int temp = no2;
//         no2 = no1 + no2;
//         no1 = temp;
//     }
// }
// ```

// Here, we maintain only two variables:

// - `no1` → Previous Fibonacci number.
// - `no2` → Current Fibonacci number.

// We calculate the next number and shift the values.

// **Important:** This is an iterative optimized Fibonacci solution, but it is not the typical DP tabulation approach because we only retain two values rather than storing all subproblem results.

// - Time Complexity: \\(O(n)\\)
// - Space Complexity: \\(O(1)\\)

// ## **Approach 3: Array (DP Tabulation)**

// This is your third approach.

// ```
// public static int[] fibSeries(int n) {
//     int[] ans = new int[n];

//     ans[0] = 0;
//     ans[1] = 1;

//     for (int i = 2; i < n; i++) {
//         ans[i] = ans[i - 1] + ans[i - 2];
//     }

//     return ans;
// }
// ```

// Output for `n = 7`:

// `[0, 1, 1, 2, 3, 5, 8]`

// Here, we store every previously calculated Fibonacci number in an array.

// For example:

// - `ans[2] = ans[1] + ans[0]`
// - `ans[3] = ans[2] + ans[1]`
// - `ans[4] = ans[3] + ans[2]`

// And so on.

// This is called **DP Tabulation (Bottom-Up DP)**.

// - Time Complexity: \\(O(n)\\)
// - Space Complexity: \\(O(n)\\)

// One small correction: your array method assumes `n >= 2`. For a general solution, handle `n == 0` and `n == 1` separately.

// # **3. Two important DP approaches**

// There are two standard ways to implement DP.

// ### **A. Memoization (Top-Down)**

// We use recursion but store calculated results in an array.

// ```
// public static int fibo(int n, int[] dp) {

//     if (n <= 1)
//         return n;

//     if (dp[n] != -1)
//         return dp[n];

//     return dp[n] = fibo(n - 1, dp) + fibo(n - 2, dp);
// }
// ```

// Calling it:

// ```
// int n = 7;
// int[] dp = new int[n + 1];

// Arrays.fill(dp, -1);

// System.out.println(fibo(n, dp));
// ```

// **How does it work?**

// 1. Initially, every array position contains `-1`.
// 2. Recursion starts calculating Fibonacci numbers.
// 3. Once a result is calculated, we store it in `dp[n]`.
// 4. If we need that result again, we directly return the stored value.

// We avoid recalculating the same subproblem.

// ### **B. Tabulation (Bottom-Up)**

// This is the approach you implemented using your array.

// ```
// int[] dp = new int[n + 1];

// dp[0] = 0;
// dp[1] = 1;

// for (int i = 2; i <= n; i++) {
//     dp[i] = dp[i - 1] + dp[i - 2];
// }
// ```

// Here:

// - We start with smaller problems.
// - Store their answers.
// - Use those answers to solve bigger problems.
// - No recursion is required.

// # **4. Important DP terminology**

// | Term                    | Meaning                                                                     |
// | ----------------------- | --------------------------------------------------------------------------- |
// | DP                      | Dynamic Programming                                                         |
// | State                   | What a particular `dp[i]` represents                                        |
// | Transition              | How we calculate the current state                                          |
// | Base Case               | Initial values from which we start                                          |
// | Memoization             | Recursion + storing results                                                 |
// | Tabulation              | Iteration + storing results                                                 |
// | Overlapping Subproblems | Same smaller problem is calculated repeatedly                               |
// | Optimal Substructure    | A larger problem's solution can be built using smaller subproblem solutions |

// For Fibonacci:

// ```
// dp[i] = dp[i - 1] + dp[i - 2];
// ```

// - State: `dp[i]` represents the Fibonacci number at index `i`.
// - Transition: Add the previous two Fibonacci numbers.
// - Base cases: `dp[0] = 0`, `dp[1] = 1`.

// # **5. Quick comparison**

// | Approach                | Time          | Space |
// | ----------------------- | ------------- | ----- |
// | Recursion               | O(2ⁿ) approx. | O(n)  |
// | Memoization             | O(n)          | O(n)  |
// | Tabulation              | O(n)          | O(n)  |
// | Iteration (2 variables) | O(n)          | O(1)  |

// # **6. Notes to remember**

// You can copy this short summary into your DSA notes:

// # Dynamic Programming (DP)

// ## What is DP?

// Dynamic Programming is an algorithmic technique that solves problems by breaking them into smaller subproblems, storing their results and reusing them instead of recalculating.

// DP is not a data structure. Arrays, 2D arrays and HashMaps can be used to store DP results.

// ## Two main approaches

// ### 1. Memoization (Top-Down)

// - Uses recursion.
// - Stores calculated results.
// - Checks whether a result already exists before calculating again.
// - Recursion moves from bigger problems to smaller problems.

// ### 2. Tabulation (Bottom-Up)

// - Uses iteration.
// - Starts with smaller subproblems.
// - Stores their results in an array/table.
// - Uses previous results to calculate bigger problems.

// ## Important terminology

// - **State:** What does `dp[i]` represent?
// - **Transition:** How do we calculate the current state?
// - **Base Case:** What are the initial known answers?
// - **Overlapping Subproblems:** Repeated calculations of the same smaller problems.
// - **Optimal Substructure:** A solution can be constructed using solutions to smaller subproblems.

// ## Fibonacci example

// Formula:

// `fib(n) = fib(n-1) + fib(n-2)`

// Tabulation:

// `dp[i] = dp[i-1] + dp[i-2]`

// Base cases:

// `dp[0] = 0`

// `dp[1] = 1`

// ## Key takeaway

// Recursion breaks problems into smaller calls.

// Memoization = Recursion + Storage.

// Tabulation = Iteration + Storage.

// ## **Next: Climbing Stairs (#70)**

// Now you're ready to start your first DP problem.

// One thing I want you to try: **Don't immediately think about arrays or DP. First think about how you would solve the problem using recursion.**

// We'll gradually convert that recursive thinking into DP.