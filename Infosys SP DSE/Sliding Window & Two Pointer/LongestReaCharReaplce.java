public class LongestReaCharReaplce {
  public static int LongestCharReplace(String str,int k){
    // int[] freq=new int[26];
    // int maxFreq=0,left=0,maxLen=0;
    // for(int right=0;right<str.length();right++){
    //   int index=str.charAt(right)-'A';
    //   System.out.println("index: "+index);
    //   freq[index]++;

    //   if(freq[index]>maxFreq)
    //     maxFreq=freq[index];

    //   while((right-left+1) - maxFreq >k){
    //     freq[str.charAt(left)-'A']--;
    //     left++;                                                                              
    //   }
    //         if(right-left+1>maxLen)
    //     maxLen=right-left+1;
    // }
    // return maxLen;

    // 
    // LET"S REVISE IT
    int left=0,maxFreq=0,maxLen=0;
    int[] freq=new int[26];
    for(int right=0;right<str.length();right++){
      int index=str.charAt(right)-'A';
      freq[index]++;
      if(freq[index]>maxFreq)
        maxFreq=freq[index];
      while((right-left+1)-maxFreq>k){
        freq[str.charAt(left)-'A']--;
        left++;
      }
      if(right-left+1 > maxLen)
        maxLen=right-left+1;
    }
    return maxLen;
  }
  public static void main(String[] args) {
          // int ans=LongestCharReplace("ABAB",2);//4
          int ans=LongestCharReplace("AABABBA",1);//4
    System.out.println("ans: "+ans);
  }
  
}






// ## **424. Longest Repeating Character Replacement**

// ### **1. Problem understanding**

// We are given a string `s` and an integer `k`.

// - We can replace at most `k` characters.
// - We need to find the longest substring that contains only the same character after replacements.

// **Example:**

// ```
// s = "AABABBA";
// k = 1;
// ```

// We can replace one `B` with `A`:

// ```
// A A B A
// ↓ ↓ ↓ ↓
// A A A A
// ```

// The longest possible substring length is `4`.

// ### **2. Pattern identification**

// **Variable Size Sliding Window + Frequency Array**

// Use this pattern when:

// - We need to find the longest substring or subarray.
// - We can modify at most `k` elements.
// - The target element is not fixed.
// - We need to choose the most frequent element in the current window as our target.

// ### **3. Main intuition**

// Unlike **Max Consecutive Ones III**, where the target is fixed as `1`, here the target can be any uppercase character (`A-Z`).

// So, we maintain the frequency of each character and consider the character with the highest frequency as our target.

// **Example:**

// ```
// Window = A A B A B

// A = 3
// B = 2
// ```

// We choose `A` as our target because it has the highest frequency.

// We only need to replace the remaining 2 characters.

// ### **4. Important formula**

// \\[ \text{Replacements Required} = \text{Window Length} - \text{Maximum Frequency} \\]

// If:

// \\[ \text{Replacements Required} > k \\]

// The window is invalid, so shrink it from the left.

// ### **5. Code**

// ```
// public static int characterReplacement(String s, int k) {
//     int left = 0, maxFreq = 0, maxLength = 0;
//     int[] freq = new int[26];

//     for (int right = 0; right < s.length(); right++) {

//         int index = s.charAt(right) - 'A';
//         freq[index]++;

//         maxFreq = Math.max(maxFreq, freq[index]);

//         while ((right - left + 1) - maxFreq > k) {
//             freq[s.charAt(left) - 'A']--;
//             left++;
//         }

//         maxLength = Math.max(maxLength, right - left + 1);
//     }

//     return maxLength;
// }
// ```

// ### **6. Important points to remember**

// | Variable    | Purpose                                |
// | ----------- | -------------------------------------- |
// | `freq[26]`  | Stores the frequency of each character |
// | `maxFreq`   | Highest frequency encountered          |
// | `left`      | Shrinks the window when invalid        |
// | `right`     | Expands the window                     |
// | `maxLength` | Stores the longest valid window        |

// **Important:** We don't decrease `maxFreq` when shrinking the window. It stores the highest frequency encountered during expansion, not necessarily the exact maximum frequency in the current window. This is intentional in the optimized solution.

// ### **7. Complexity**

// - **Time:** O(n) — each character is added and removed at most once. Updating `maxFreq` takes O(1).
// - **Space:** O(1) — frequency array always contains 26 elements.

// ### **8. Connection with previous sliding-window problems**

// | Problem                           | What we track               | Invalid condition            |
// | --------------------------------- | --------------------------- | ---------------------------- |
// | Max Consecutive Ones III          | Number of zeros             | `zeroCount > k`              |
// | Longest Subarray After Deleting 1 | Number of zeros             | `zeroCount > 1`              |
// | Character Replacement             | Maximum character frequency | `windowLength - maxFreq > k` |

// **Reusable pattern identification:**

// When the problem asks for the longest substring where at most `k` changes are allowed:

// 1. Expand the window.
// 2. Track the information needed to calculate required changes.
// 3. Shrink while required changes exceed `k`.
// 4. Update the maximum valid window length.

// The key distinction: **If the target is fixed, count the elements that need changing. If the target is flexible, use the most frequent element as the target.**