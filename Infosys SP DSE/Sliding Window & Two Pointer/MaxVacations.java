
public class MaxVacations {
  public static int maxVac(int No_of_days,int total_obligations,int no_of_obligation_can_cancel,int[] days){
    int left=0,MaxVacations=0;
    for(int right=0;right<total_obligations;right++){
      while(right-left+1>no_of_obligation_can_cancel)
        left++;
      int startDay=left==0?1:days[left-1]+1;
      int endday=right==total_obligations-1?No_of_days:days[right+1]-1;
      int vacationDays=endday-startDay+1;
      MaxVacations=Math.max(vacationDays,MaxVacations);
    System.out.println("MaxVacations: "+MaxVacations+" vacationDays: "+vacationDays);

    }
    return MaxVacations;
  }

  public static void main(String[] args) {
    int ans=maxVac(20,5,2,new int[]{3, 8, 12, 15, 18});
    System.out.println("ans: "+ans);
  }
  
}



// # **Pattern Notes: Andy's Vacation – Sliding Window on Obligations**

// ## **1. Problem Understanding**

// We have:

// ```
// N = 20;  // Total days
// M = 5;   // Total obligations
// K = 2;   // Maximum obligations we can cancel

// days = {3, 8, 12, 15, 18};
// ```

// We need to find the maximum consecutive vacation days by cancelling at most K obligations.

// ## **2. Core Intuition**

// We use the same Variable Size Sliding Window pattern.

// But here's an important difference:

// In Max Consecutive Ones, we traversed the entire binary array because every element contained useful information (0 or 1).

// Here, we don't need to traverse all 20 days individually.

// Why?

// Because `days[]` already contains the positions of all the obligations.

// The remaining days are automatically free.

// For example:

// ```
// Days:          1  2  3  4  5  6  7  8  9  10 11 12 ...
// Obligations:       3              8          12
// ```

// We only need to know where the obligations are to calculate the maximum continuous free period.

// **Therefore, we apply Sliding Window on the obligation array, not on all calendar days.**

// ## **3. How does our window work?**

// We maintain:

// ```
// int left = 0;
// ```

// And iterate using:

// ```
// for (int right = 0; right < total_obligations; right++)
// ```

// - `left` = Index of the first obligation we are cancelling.
// - `right` = Index of the last obligation we are cancelling.

// Our window represents the group of consecutive obligations that we choose to cancel.

// Since we can cancel at most K obligations:

// ```
// while (right - left + 1 > K) {
//     left++;
// }
// ```

// This ensures that our window never contains more than K obligations.

// **Remember:** `right - left + 1` gives the number of obligations in the window, not the number of vacation days.

// ## **4. The Most Important Part: Calculate StartDay and EndDay**

// This is where Andy's problem differs from Max Consecutive Ones.

// Our window tells us which obligations we are cancelling.

// Now we need to find the actual vacation range around those obligations.

// Let's understand both calculations.

// ### **A. Calculate startDay**

// ```
// int startDay = left == 0 ? 1 : days[left - 1] + 1;
// ```

// There are two possibilities.

// **Case 1:&#x20;**`left == 0`

// We are cancelling obligations starting from the first obligation.

// For example:

// ```
// days = [3, 8, 12, 15, 18]
// left = 0
// ```

// There is no previous obligation before day 3.

// Therefore, Andy can start his vacation from day 1.

// ```
// startDay = 1;
// ```

// **Case 2:&#x20;**`left != 0`

// Suppose:

// ```
// left = 1
// days = [3, 8, 12, 15, 18]
// ```

// We are cancelling from day 8 onwards.

// But day 3 is an obligation that we haven't cancelled.

// Therefore, vacation must start after day 3.

// ```
// startDay = days[left - 1] + 1;

//          = days[0] + 1;

//          = 3 + 1;

//          = 4;
// ```

// **Why&#x20;**`left - 1`**?**

// Because the element immediately before our cancellation window is an obligation we cannot cancel.

// We start vacation from the next day.

// ### **B. Calculate endDay**

// ```
// int endDay = right == total_obligations - 1
//              ? No_of_days
//              : days[right + 1] - 1;
// ```

// Again, two possibilities.

// **Case 1:&#x20;**`right`**&#x20;is the last obligation**

// For example:

// ```
// right = 4
// days = [3, 8, 12, 15, 18]
// ```

// We are cancelling through the last obligation, day 18.

// There is no remaining obligation after it.

// Therefore, vacation can continue until the last available day.

// ```
// endDay = No_of_days; // 20
// ```

// **Case 2:&#x20;**`right`**&#x20;is not the last obligation**

// Suppose:

// ```
// right = 2
// days = [3, 8, 12, 15, 18]
// ```

// We are cancelling obligations through day 12.

// But day 15 is the next obligation that we haven't cancelled.

// Therefore, vacation must end before day 15.

// ```
// endDay = days[right + 1] - 1;

//        = days[3] - 1;

//        = 15 - 1;

//        = 14;
// ```

// **Why&#x20;**`right + 1`**?**

// Because the element immediately after our cancellation window is an obligation we cannot cancel.

// We end vacation one day before it.

// ## **5. Calculate Vacation Length**

// Now we have the actual vacation boundaries.

// ```
// int vacationDays = endDay - startDay + 1;
// ```

// Why `+1`?

// Because both starting and ending days are included.

// For example:

// ```
// startDay = 4
// endDay = 14

// vacationDays = 14 - 4 + 1
//              = 11
// ```

// Finally:

// ```
// MaxVacations = Math.max(vacationDays, MaxVacations);
// ```

// We keep the maximum vacation length found so far.

// ## **6. Complete Java Code**

// ```

// public class MaxVacations {

//     public static int maxVac(int No_of_days,
//                              int total_obligations,
//                              int no_of_obligation_can_cancel,
//                              int[] days) {

//         int left = 0, MaxVacations = 0;

//         for (int right = 0; right < total_obligations; right++) {

//             // Shrink if cancellation limit exceeds K
//             while (right - left + 1 > no_of_obligation_can_cancel) {
//                 left++;
//             }

//             // Calculate vacation boundaries
//             int startDay = left == 0 ? 1 : days[left - 1] + 1;

//             int endday = right == total_obligations - 1
//                     ? No_of_days
//                     : days[right + 1] - 1;

//             // Calculate vacation length
//             int vacationDays = endday - startDay + 1;

//             // Update maximum
//             MaxVacations = Math.max(vacationDays, MaxVacations);
//         }

//         return MaxVacations;
//     }

//     public static void main(String[] args) {
//         int ans = maxVac(20, 5, 2, new int[]{3, 8, 12, 15, 18});

//         System.out.println("ans: " + ans); // 11
//     }
// }

// ```

// ## **7. General Pattern Notes – What to remember?**

// | Concept            | Max Consecutive Ones     | Andy's Vacation            |
// | ------------------ | ------------------------ | -------------------------- |
// | Window operates on | Entire binary array      | Obligation array           |
// | `left`             | Starting index           | First cancelled obligation |
// | `right`            | Ending index             | Last cancelled obligation  |
// | Window condition   | Zero count ≤ K           | Window size ≤ K            |
// | Answer calculation | `right-left+1`           | `endDay-startDay+1`        |
// | Shrinking          | Remove zero contribution | Move left forward          |

// **Common pattern in both:**

// 1. Expand using `right`.
// 2. Check whether the window is valid.
// 3. Shrink using `left` if invalid.
// 4. Calculate the answer for the valid window.
// 5. Update the maximum.

// ## **8. Complexity**

// - Time: \\(O(M)\\) — both pointers move forward at most M times.
// - Space: \\(O(1)\\) — only a few variables are used.

// *Assumption: The obligation array is sorted and contains distinct valid days.*

// ### **My suggestion for your DSA notes**

// Keep these two problems under the same pattern:

// **Variable Size Sliding Window – At Most K**

// - Problem 1: Max Consecutive Ones III — maintain a count of zeros.
// - Problem 2: Andy's Vacation — maintain a window of cancellable obligations and calculate the actual interval using boundaries.

// The biggest lesson from Andy's problem:

// **Sometimes the sliding window doesn't directly represent the answer. It helps identify a valid range, and then we calculate the actual answer using the elements just outside that range.**

// That's a useful pattern to recognize in future DSA problems.
