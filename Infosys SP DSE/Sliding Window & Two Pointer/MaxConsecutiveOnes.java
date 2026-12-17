public class MaxConsecutiveOnes {
  public static int maxConsOnes(int[] a,int flips){
    // int left=0,zeroCount=0,maxOnes=0;
    // for(int right=0;right<a.length;right++){
    //   if(a[right]==0)
    //     zeroCount++;
    //   while(zeroCount>flips){
    //     if(a[left]==0)
    //       zeroCount--;
    //     left++;
    //   }
    //   if(right-left+1>maxOnes)
    //     maxOnes=right-left+1;
      
    // }
    // return maxOnes;

    // 
    // Let's REVISE
    // int zeroCounts=0,left=0,maxLen=0;
    // for(int right=0;right<a.length;right++){
    //   if(a[right]==0)
    //     zeroCounts++;
    //   while(zeroCounts>flips){
    //     System.out.println("hello");
    //     if(a[left]==0){
    //       zeroCounts--;
    //     }
    //     left++;
    //   }
    //   System.out.println("right: "+right+" left: "+left+" zeroCounts: "+zeroCounts+" maxLen: "+maxLen);
    //   if(right-left+1 >maxLen)
    //     maxLen=right-left+1;
    // }
    // return  maxLen;

    // LET"S REVISE AGIAN 
    int maxOnes=0,currentZeros=0,left=0;
    for(int right=0;right<a.length;right++){
      if(a[right]==0)
        currentZeros++;
      while(currentZeros>flips){
        if(a[left]==0)
          currentZeros--;
        left++;
      }
      if(right-left+1>maxOnes)
        maxOnes=right-left+1;

    }
    return maxOnes;
  }
    public static void main(String[] args) {
    // int ans=maxConsOnes(new int[]{1,1,1,0,0,0,1,1,1,1,0},2); //6
    int ans=maxConsOnes(new int[]{0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1},3); //10
    System.out.println("ans: "+ans);
  }
  
}





// # **Pattern Notes: Variable Size Sliding Window – At Most K**

// ## **1. Problem Understanding**

// **Max Consecutive Ones III**

// Given a binary array containing `0s` and `1s`, find the maximum number of consecutive ones we can obtain by flipping at most `K` zeros into ones.

// Example:

// ```
// int[] a = {0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1};
// int flips = 3;
// ```

// Output:

// ```
// 10
// ```

// ## **2. Core Intuition**

// We use a variable-size sliding window with two pointers.

// - `left` → Starting index of the window.
// - `right` → Ending index of the window.
// - `zeroCount` → Number of zeros inside the current window.
// - `maxOnes` → Maximum valid window length found so far.

// **Main idea:**

// 1. Expand the window using `right`.
// 2. Whenever we encounter `0`, increment `zeroCount`.
// 3. If `zeroCount > flips`, shrink the window using `left`.
// 4. Whenever we have a valid window, calculate its length.
// 5. Update the maximum length.

// ## **3. Important Logic**

// **A. Expand the window**

// ```
// if (a[right] == 0)
//     zeroCount++;
// ```

// We only track zeros because those are the elements we need to flip.

// **B. Shrink the window when invalid**

// ```
// while (zeroCount > flips) {
//     if (a[left] == 0)
//         zeroCount--;

//     left++;
// }
// ```

// If zeros exceed our allowed flips, move `left` forward.

// If the element leaving the window is zero, decrease `zeroCount`.

// Keep shrinking until the window becomes valid.

// **C. Calculate maximum window length**

// ```
// maxOnes = Math.max(maxOnes, right - left + 1);
// ```

// We don't need a separate variable to count the ones!

// Why?

// Because:

// \\[ \text{Window Length} = right-left+1 \\]

// And all zeros inside the valid window can be flipped into ones.

// ## **4. Java Code**

// ```

// public class MaxConsecutiveOnes {

//     public static int maxConsOnes(int[] a, int flips) {

//         int left = 0, zeroCount = 0, maxOnes = 0;

//         for (int right = 0; right < a.length; right++) {

//             if (a[right] == 0)
//                 zeroCount++;

//             while (zeroCount > flips) {
//                 if (a[left] == 0)
//                     zeroCount--;

//                 left++;
//             }

//             if (right - left + 1 > maxOnes)
//                 maxOnes = right - left + 1;
//         }

//         return maxOnes;
//     }

//     public static void main(String[] args) {
//         int ans = maxConsOnes(
//             new int[]{0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1},
//             3
//         );

//         System.out.println("ans: " + ans); // 10
//     }
// }

// ```

// ## **5. General Sliding Window Pattern**

// Reusable template

// This is the pattern worth remembering:

// ```
// int left = 0;
// int count = 0;
// int maxLength = 0;

// for (int right = 0; right < arr.length; right++) {

//     // 1. Add the current element to the window
//     // Update count/state

//     // 2. Shrink while the window is invalid
//     while (/* invalid condition */) {

//         // Remove the contribution of arr[left]
//         left++;
//     }

//     // 3. Update the answer for a valid window
//     maxLength = Math.max(maxLength, right - left + 1);
// }
// ```

// ## **6. Pattern Recognition – When to use it?**

// Look for these clues:

// - Maximum consecutive elements.
// - Longest continuous subarray.
// - At most K changes/flips/deletions.
// - Longest substring satisfying a condition.
// - Maximum window length with a restriction.

// The common structure is:

// **Expand → Check condition → Shrink if invalid → Update maximum.**

// ## **7. Complexity**

// | Complexity | Value | Reason                                     |
// | ---------- | ----- | ------------------------------------------ |
// | Time       | O(n)  | Both pointers move forward at most n times |
// | Space      | O(1)  | Only a few variables                       |

// ## **One important distinction for future problems**

// You just learned a very useful pattern:

// - **At most K:** Maintain a valid window and update the maximum.
// - **Exactly K:** Often solve using `AtMost(K) - AtMost(K-1)` for counting problems.

// Don't mix these two approaches.

// **Your key takeaway:** We don't need to count everything inside the window. We only maintain the information required to determine whether the window is valid. The window length gives us the answer.

// That's the actual beauty of Sliding Window!