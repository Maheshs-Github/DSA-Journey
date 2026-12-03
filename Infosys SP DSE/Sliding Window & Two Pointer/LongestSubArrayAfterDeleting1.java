public class LongestSubArrayAfterDeleting1 {
  public static int arrayAfterDeletion(int[] a){
    // int left=0,zeroCount=0,maxSize=0;
    // for (int right = 0; right < a.length; right++) {
    //   if(a[right]==0)
    //     zeroCount++;
    //   while(zeroCount>1){
    //     if(a[left]==0)
    //       zeroCount--;
    //     left++;
    //   }
    //   if(right-left+1>maxSize)
    //   maxSize=right-left+1;
        
    // }
    // return (maxSize==0?0:maxSize-1);

    // 
    // Let's REVISE 
    int zeroCounts=0,left=0,maxLen=0;
    for(int right=0;right<a.length;right++){
      if(a[right]==0)
        zeroCounts++;
      while(zeroCounts>1){
        if(a[left]==0)
          zeroCounts--;
        left++;
      }
      if(right-left+1 > maxLen)
        maxLen=right-left+1;
    }
    return (maxLen==0?0:maxLen-1);

  }
  
    public static void main(String[] args) {
    int ans=arrayAfterDeletion(new int[]{1,1,0,1});//3
    // int ans=arrayAfterDeletion(new int[]{1,1,1});//2
    System.out.println("ans: "+ans);
  }
}




// # **Pattern Notes: Longest Subarray of 1s After Deleting One Element**

// ## **1. Problem Understanding**

// Given a binary array, delete exactly one element and find the maximum number of consecutive `1s` remaining.

// Example:

// ```
// int[] a = {1, 1, 0, 1};
// ```

// We can delete the zero:

// ```
// Original:  1  1  0  1
// Delete:          X

// Result:    1  1  1
// ```

// Output:

// ```
// 3
// ```

// Another example:

// ```
// int[] a = {1, 1, 1};
// ```

// We must delete exactly one element, even though there are no zeros.

// ```
// Original:  1  1  1
// Delete:    X

// Result:    1  1
// ```

// Output:

// ```
// 2
// ```

// ## **2. Core Intuition**

// We use the same Variable Size Sliding Window pattern.

// The idea:

// - Maintain a window containing at most one zero.
// - `left` represents the starting index.
// - `right` represents the ending index.
// - `zeroCount` tracks zeros inside the window.
// - If we encounter more than one zero, shrink the window.
// - Keep updating the maximum window length.

// Why at most one zero?

// Because we can delete one element. If that element is zero, all remaining elements in the window are ones after deletion.

// ## **3. Important Logic**

// **A. Expand the window**

// ```
// if (a[right] == 0)
//     zeroCount++;
// ```

// **B. Shrink if there are more than one zero**

// ```
// while (zeroCount > 1) {
//     if (a[left] == 0)
//         zeroCount--;

//     left++;
// }
// ```

// **C. Update maximum window size**

// ```
// maxSize = Math.max(maxSize, right - left + 1);
// ```

// Notice that this calculates the window size, which includes the one element we will delete.

// **D. Subtract one from the final answer**

// ```
// return maxSize - 1;
// ```

// Why?

// Because the problem requires deleting exactly one element.

// Our window allows one zero, but that zero is still included in `maxSize`.

// So we subtract one to account for the deletion.

// ## **4. Your Java Code**

// ```

// public class LongestSubArrayAfterDeleting1 {

//     public static int arrayAfterDeletion(int[] a) {

//         int left = 0, zeroCount = 0, maxSize = 0;

//         for (int right = 0; right < a.length; right++) {

//             if (a[right] == 0)
//                 zeroCount++;

//             while (zeroCount > 1) {
//                 if (a[left] == 0)
//                     zeroCount--;

//                 left++;
//             }

//             maxSize = Math.max(maxSize, right - left + 1);
//         }

//         return maxSize - 1;
//     }

//     public static void main(String[] args) {

//         System.out.println(
//             arrayAfterDeletion(new int[]{1, 1, 0, 1})
//         ); // 3

//         System.out.println(
//             arrayAfterDeletion(new int[]{1, 1, 1})
//         ); // 2
//     }
// }

// ```

// ## **5. Why is this pattern similar to previous problems?**

// | Problem                    | Window condition   | Final calculation          |
// | -------------------------- | ------------------ | -------------------------- |
// | Max Consecutive Ones III   | `zeroCount <= K`   | `right - left + 1`         |
// | Andy's Vacation            | Window size `<= K` | Calculate using boundaries |
// | After Deleting One Element | `zeroCount <= 1`   | `maxSize - 1`              |

// The common structure remains:

// ```
// Expand → Check → Shrink → Update Maximum
// ```

// ## **6. Complexity**

// - Time Complexity: \\(O(n)\\)
// - Space Complexity: \\(O(1)\\)

// Both pointers move only forward.

// ## **One important correction to remember**

// Your code currently has:

// ```
// return (maxSize == 0 ? 0 : maxSize - 1);
// ```

// You can simplify this to:

// ```
// return maxSize - 1;
// ```

// Because the input array is assumed to be non-empty, and the window will always have at least one element.

// Also, remember the difference:

// - Max Consecutive Ones III: We can flip up to K zeros.
// - Delete One Element: We must delete exactly one element, even if the array contains only ones.

// **Key pattern takeaway:** When a problem asks for the longest consecutive sequence after deleting one element, maintain a window with at most one zero and subtract one from its maximum length.