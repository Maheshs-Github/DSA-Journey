import java.util.ArrayList;

public class NoOfDiffNumbersInString {
  public static int NoOfDiffNums(String str){
    // StringBuilder s1=new StringBuilder();
    // i tried withthe no apprach, but they are kind of too long we need the String here and why we were using the integer or double in 1st place 001 - 1 , just for that 
  //   double no=0;
  //   ArrayList<Double> a=new ArrayList<>();
  //   for (int i = 0; i < str.length(); i++) {
  //     System.out.println("for i: "+i+" char: "+str.charAt(i)+" no: "+no+" a: "+a);
  //     if(Character.isDigit(str.charAt(i))){
  //       int digit=str.charAt(i)-'0';
  //       no=no*10+digit;
  //     }
  //     else{

  //     if(i>0 && !(Character.isDigit(str.charAt(i))) && (Character.isDigit(str.charAt(i-1))) && !a.contains(no)){
  //       a.add(no);
  //       no=0;
  //     }
  //     else if(a.contains(no))
  //       no=0;
  //   }
  // }
  //   if(no>0 && !a.contains(no)){
  //       a.add(no);
  //   }
  //   return  a.size();


  // Let's see with the String 
  StringBuilder s1=new StringBuilder();
  ArrayList<String> a1=new ArrayList<>();
  for (int i = 0; i < str.length(); i++) {
      System.out.println("for i: "+i+" char: "+str.charAt(i)+" s1: "+s1+" a1: "+a1);
    if(Character.isDigit(str.charAt(i))){
      // if(s1.length()<1 && str.charAt(i)=='0'){
      //   continue;
      // }
      if(s1.length()<1 && str.charAt(i)=='0' &&
   i+1 < str.length() && Character.isDigit(str.charAt(i+1))){
    continue;
}
      s1.append(str.charAt(i));

    }
    else{
    if(i>0 &&!(Character.isDigit(str.charAt(i))) && Character.isDigit(str.charAt(i-1)) && !(a1.contains(s1.toString()))){
      a1.add(s1.toString());
      s1.setLength(0);
    }
    else if(a1.contains(s1.toString()))
      s1.setLength(0);
  
  }

  }
  if(s1.length()>0 && !(a1.contains(s1.toString()))){
    a1.add(s1.toString());
  }
  return  a1.size();

  }

  public static void main(String[] args) {
    // int ans=NoOfDiffNums("a123bc34d8ef34");//3
    // int ans=NoOfDiffNums("leet1234code234");//2
    int ans=NoOfDiffNums("a1b01c001");//1

    System.out.println("Ans: "+ans);
    
  }
  
}



// 
// 
// Notes & Understanding 
// # **Number of Different Integers in a String – LeetCode Notes**

// ## **1. Understanding the Problem**

// We are given a string containing lowercase English letters and digits. We need to count how many **different integer values** appear in the string.

// Important points:

// - Numbers are formed by consecutive digits.
// - Letters separate one number from another.
// - Leading zeros are ignored when comparing numbers.
// - We count only distinct numbers.

// **Examples:**

// | Input               | Numbers found  | Output |
// | ------------------- | -------------- | ------ |
// | `"a123bc34d8ef34"`  | 123, 34, 8, 34 | 3      |
// | `"leet1234code234"` | 1234, 234      | 2      |
// | `"a1b01c001"`       | 1, 1, 1        | 1      |

// The interesting part is handling leading zeros.

// For example:

// `001`, `01`, `1` all represent the same integer: `1`.

// ## **2. Approach 1 – Using Integer / Number Construction**

// Our initial thought was to build the number digit by digit.

// We used:

// ```
// double no = 0;
// ArrayList<Double> a = new ArrayList<>();
// ```

// **Logic:**

// 1. Traverse the string character by character.
// 2. If the character is a digit, convert it into an integer.
// 3. Construct the number using:

// ```
// no = no * 10 + digit;
// ```

// 4. If we encounter a non-digit, check whether the previous character was a digit.
// 5. If yes, we have reached the end of a number.
// 6. Check whether the number already exists in the ArrayList.
// 7. If it doesn't exist, add it.
// 8. Reset `no = 0` to prepare for the next number.

// ### **Why do we use&#x20;**`i > 0`**?**

// ```
// if (i > 0 &&
//     !Character.isDigit(str.charAt(i)) &&
//     Character.isDigit(str.charAt(i-1)))
// ```

// We use `i > 0` because we are accessing `i-1`.

// We also check whether:

// - Current character is a non-digit.
// - Previous character is a digit.

// This tells us that a number has just ended.

// ### **Why do we reset&#x20;**`no = 0`**?**

// After processing a number, we need to start building the next number from zero.

// ```
// no = 0;
// ```

// ### **What if the number already exists?**

// ```
// else if (a.contains(no))
//     no = 0;
// ```

// We don't add duplicates, but we still reset the current number.

// ### **Why do we check outside the loop?**

// Consider:

// `"abc123"`

// The loop ends immediately after processing `3`. There is no non-digit after the number to trigger our number-ending condition.

// Therefore, we need a final check:

// ```
// if (no > 0 && !a.contains(no)) {
//     a.add(no);
// }
// ```

// This handles a number that continues until the end of the string.

// ### **Why did we move away from this approach?**

// Our main concern was the size of the number.

// - `int` has a limited range.
// - `long` also has a limited range.
// - `double` can lose integer precision for sufficiently large values.

// We needed an approach that could handle long numeric sequences without converting them into primitive numeric types.

// ## **3. Approach 2 – Using StringBuilder (Final Approach)**

// Instead of constructing an actual number, we construct the number as a string.

// We use:

// ```
// StringBuilder s1 = new StringBuilder();
// ArrayList<String> a1 = new ArrayList<>();
// ```

// - `s1` → Stores the current number.
// - `a1` → Stores all distinct numbers found so far.

// ### **Step 1: Check whether the character is a digit**

// ```
// if (Character.isDigit(str.charAt(i))) {
// ```

// If it is a digit, we append it to `s1`.

// But before appending, we need to handle leading zeros.

// ### **Step 2: Handle leading zeros**

// ```
// if (s1.length() < 1 && str.charAt(i) == '0' &&
//     i+1 < str.length() &&
//     Character.isDigit(str.charAt(i+1))) {
//     continue;
// }
// ```

// Let's understand this condition.

// | Condition                            | Purpose                              |
// | ------------------------------------ | ------------------------------------ |
// | `s1.length() < 1`                    | Current number is empty              |
// | `str.charAt(i) == '0'`               | Current character is zero            |
// | `i+1 < str.length()`                 | Ensures the next index exists        |
// | `Character.isDigit(str.charAt(i+1))` | Checks whether another digit follows |

// **Why do we use&#x20;**`continue`**?**

// If the current zero is at the beginning of a multi-digit number, we skip it.

// Example: `"001"`

// - First `0` → Next character is a digit, skip.
// - Second `0` → Next character is a digit, skip.
// - `1` → Append.

// Result stored in `s1`: `"1"`.

// An important detail: if the number is just `"0"`, we must not skip it. That's why we check whether another digit follows.

// ### **Step 3: Handle non-digit characters**

// ```
// else {
//     if (i > 0 &&
//         !(Character.isDigit(str.charAt(i))) &&
//         Character.isDigit(str.charAt(i-1)) &&
//         !(a1.contains(s1.toString()))) {

//         a1.add(s1.toString());
//         s1.setLength(0);
//     }
//     else if (a1.contains(s1.toString()))
//         s1.setLength(0);
// }
// ```

// Here, we use the same basic logic as our first approach.

// When we encounter a non-digit:

// 1. Check whether the previous character was a digit.
// 2. If yes, the current number has ended.
// 3. Check whether that number already exists in `a1`.
// 4. If it doesn't exist, add it.
// 5. Clear `s1` to prepare for the next number.

// **What is&#x20;**`s1.setLength(0)`**?**

// This clears the StringBuilder.

// Previously, we used:

// ```
// no = 0;
// ```

// Now, because we are working with strings, we use:

// ```
// s1.setLength(0);
// ```

// Both operations reset the current number so we can process the next one.

// ### **Step 4: Check after the loop**

// ```
// if (s1.length() > 0 && !(a1.contains(s1.toString()))) {
//     a1.add(s1.toString());
// }
// ```

// Why do we need this?

// Consider:

// `"leet1234"`

// The string ends with a number. There is no non-digit character after `1234` to trigger our number-ending condition.

// So we perform a final check outside the loop.

// ## **4. Dry Run – Understanding the Leading Zero Case**

// Input: `"a1b01c001"`

// **Iteration walkthrough**

// 1. **Encounter&#x20;**`1`

//    `s1 = "1"`
// 2. **Encounter&#x20;**`b`

//    Number ended. Add `"1"` to `a1`.

//    a1 = ["1"]

//    `s1.setLength(0)`
// 3. **Encounter&#x20;**`01`

//    First zero is skipped because another digit follows.

//    `1` is appended.

//    `s1 = "1"`
// 4. **Encounter&#x20;**`c`

//    `"1"` already exists in `a1`.

//    Don't add it. Clear `s1`.
// 5. **Encounter&#x20;**`001`

//    First zero → skipped.

//    Second zero → skipped.

//    `1` → appended.

//    `s1 = "1"`
// 6. **End of string**

//    `"1"` already exists in `a1`, so don't add it again.

// **Final result**

// # **1**

// ## **5. Complete Code – String Approach**

// ```

// import java.util.ArrayList;

// public class NoOfDiffNumbersInString {

//     public static int NoOfDiffNums(String str) {

//         StringBuilder s1 = new StringBuilder();
//         ArrayList<String> a1 = new ArrayList<>();

//         for (int i = 0; i < str.length(); i++) {

//             if (Character.isDigit(str.charAt(i))) {

//                 if (s1.length() < 1 &&
//                     str.charAt(i) == '0' &&
//                     i+1 < str.length() &&
//                     Character.isDigit(str.charAt(i+1))) {
//                     continue;
//                 }

//                 s1.append(str.charAt(i));

//             } else {

//                 if (i > 0 &&
//                     Character.isDigit(str.charAt(i-1)) &&
//                     !a1.contains(s1.toString())) {

//                     a1.add(s1.toString());
//                     s1.setLength(0);

//                 } else if (a1.contains(s1.toString())) {
//                     s1.setLength(0);
//                 }
//             }
//         }

//         if (s1.length() > 0 &&
//             !a1.contains(s1.toString())) {

//             a1.add(s1.toString());
//         }

//         return a1.size();
//     }
// }

// ```

// ## **6. Complexity Analysis**

// Let `n` be the length of the input string and `k` be the number of distinct numbers.

// **Time Complexity: O(n²) worst case**

// - Traversing the string → O(n).
// - `Character.isDigit()` → O(1).
// - `StringBuilder.append()` → amortized O(1) per character.
// - `setLength(0)` → O(1).
// - `toString()` creates a string copy → proportional to the current number's length.
// - `ArrayList.contains()` → O(k) comparisons, with string comparisons potentially taking O(n).

// In the worst case, checking the ArrayList repeatedly can result in O(n²) time.

// **Space Complexity: O(n)**

// - `StringBuilder` stores the current number.
// - `ArrayList` stores distinct numbers.
// - Stored strings together can require O(n) space.

// ## **7. Important Patterns & Concepts to Remember**

// These are the useful concepts from this problem that you can reuse in other string problems.

// | Pattern / Concept        | Usage                                        |
// | ------------------------ | -------------------------------------------- |
// | `Character.isDigit()`    | Identify numeric characters                  |
// | `Character.isLetter()`   | Identify alphabetic characters               |
// | `i > 0`                  | Safely access the previous character         |
// | `i+1 < str.length()`     | Safely access the next character             |
// | `continue`               | Skip the current iteration                   |
// | `StringBuilder.append()` | Build a string character by character        |
// | `setLength(0)`           | Clear StringBuilder for reuse                |
// | `toString()`             | Convert StringBuilder into String            |
// | `ArrayList.contains()`   | Check whether an element already exists      |
// | Final check outside loop | Handle a number ending at the last character |

// ### **8. Most Important Learnings**

// **1. Integer vs String approach**

// The integer approach naturally treats `001`, `01` and `1` as the same numeric value, but primitive types have size and precision limitations.

// The String approach handles arbitrarily long numbers, but we must normalize leading zeros ourselves.

// **2. Handling consecutive groups**

// We used the previous character to identify when a number ends.

// ```
// Character.isDigit(str.charAt(i-1))
// ```

// This is a useful pattern whenever we need to identify boundaries between groups of characters.

// **3. Reusing StringBuilder**

// Instead of creating a new StringBuilder for every number, we reuse the same one:

// ```
// s1.setLength(0);
// ```

// **4. Handling the last group**

// Always think about what happens when the input ends with the group you are processing. There may be no next character to trigger your normal processing condition.

// **My observation about your learning from this problem:** The most valuable part wasn't just counting distinct numbers. It was understanding how to detect the beginning and ending of a group, reuse a StringBuilder, normalize leading zeros, and handle the final group separately.

// These are reusable string-processing patterns that will come up in many more DSA problems.