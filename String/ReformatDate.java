public class ReformatDate {

  public static String getMonth(String month){
    switch (month.toLowerCase()) {
        case "jan":
            return "01";
                case "feb":
            return "02";
             case "mar":
            return "03";
                    case "apr":
            return "04";
                    case "may":
            return "05";
                    case "jun":
            return "06";
                    case "jul":
            return "07";
                    case "aug":
            return "08";
                    case "sep":
            return "09";
                    case "oct":
            return "10";
                    case "nov":
            return "11";
                    case "dec":
            return "12";
        default:
            throw new AssertionError();
    }
  }
  public static String getDay(String day){
    StringBuilder sb = new StringBuilder("");
    for(int i=0;i<day.length();i++){
      if(Character.isDigit(day.charAt(i)))
        sb.append(day.charAt(i));
    }
    if(sb.length()==1)
      sb.insert(0, "0");
    return sb.toString();
  }

  public static String formatDate(String str){
    // StringBuilder sb = new StringBuilder("");
    String[] ans=str.split(" ");
      // for (int i = 0; i < ans.length; i++) {
      //     if(i==0){
      //       sb.insert(0,"-"+getDay(ans[i]));
      //     }
      //               if(i==1){
      //       sb.insert(0,"-"+getMonth(ans[i]));
      //     }
      //     if(i==2){
      //       sb.insert(0,ans[i]);
      //     }
      // }
    // return  sb.toString();

    // 
    // 
    // here we do not need to interte or store in it diff variable we are directly returning it 
    return  ans[2] + "-" + getMonth(ans[1]) + "-" + getDay(ans[0]);
  }
  
    public static void main(String[] args) {
    String ans=formatDate("20th Oct 2052");//Ans: 2052-10-20
    // String ans=formatDate("6th Jun 1933");//Ans: 1933-06-06

    System.out.println("Ans: "+ans);
    
  }
}



// 
// 
// 
// # **Reformat Date – LeetCode Notes**

// ## **1. Understanding the Problem**

// We are given a date in the following format:

// `"20th Oct 2052"`

// We need to convert it into:

// `"2052-10-20"`

// The date contains three parts:

// 1. **Day:** `20th`, `6th`, `13th` etc.
// 2. **Month:** `Jan`, `Feb`, `Mar` etc.
// 3. **Year:** `2052`

// Our task is to extract these parts and rearrange them into `YYYY-MM-DD` format.

// ## **2. Approach – Separation of Operations**

// We divide the problem into three methods to handle each operation separately.

// ### **Step 1: Split the string**

// ```
// String[] ans = str.split(" ");
// ```

// We use `split(" ")` to separate the date into three parts.

// Example:

// Input: `"6th Jun 1933"`

// | Index | Value |
// | ----- | ----- |
// | 0     | 6th   |
// | 1     | Jun   |
// | 2     | 1933  |

// Now we can process each part independently.

// ### **Step 2: Extract the day –&#x20;**`getDay()`

// The day contains ordinal suffixes such as:

// - `1st`
// - `2nd`
// - `3rd`
// - `13th`
// - `20th`

// We only need the numeric portion.

// ```
// public static String getDay(String day) {
//     StringBuilder sb = new StringBuilder("");

//     for (int i = 0; i < day.length(); i++) {
//         if (Character.isDigit(day.charAt(i)))
//             sb.append(day.charAt(i));
//     }

//     if (sb.length() == 1)
//         sb.insert(0, "0");

//     return sb.toString();
// }
// ```

// **Understanding:**

// - Use `Character.isDigit()` to identify numeric characters.
// - Append only digits to the StringBuilder.
// - If the resulting day has only one digit, insert `0` at index `0`.

// Examples:

// | Input  | Output |
// | ------ | ------ |
// | `6th`  | `06`   |
// | `13th` | `13`   |
// | `20th` | `20`   |

// ### **Step 3: Convert the month –&#x20;**`getMonth()`

// We use a `switch` statement to convert the month abbreviation into its numeric representation.

// ```
// public static String getMonth(String month) {
//     switch (month.toLowerCase()) {
//         case "jan": return "01";
//         case "feb": return "02";
//         case "mar": return "03";
//         case "apr": return "04";
//         case "may": return "05";
//         case "jun": return "06";
//         case "jul": return "07";
//         case "aug": return "08";
//         case "sep": return "09";
//         case "oct": return "10";
//         case "nov": return "11";
//         case "dec": return "12";
//         default: throw new AssertionError();
//     }
// }
// ```

// For example:

// `Jun → 06`

// ### **Step 4: Construct the final date**

// We have all three parts:

// - Year → `ans[2]`
// - Month → `getMonth(ans[1])`
// - Day → `getDay(ans[0])`

// We can directly concatenate them:

// ```
// return ans[2] + "-" + getMonth(ans[1]) + "-" + getDay(ans[0]);
// ```

// **Alternative: Using StringBuilder**

// We can also construct the date using `insert()` at index `0`.

// ```
// sb.insert(0, "-" + getDay(ans[0]));
// sb.insert(0, "-" + getMonth(ans[1]));
// sb.insert(0, ans[2]);
// ```

// Both approaches produce the same result.

// However, direct concatenation is simpler here because we already know the order of the three components.

// ## **3. Complete Code**

// ```

// public class ReformatDate {

//     public static String getMonth(String month) {
//         switch (month.toLowerCase()) {
//             case "jan": return "01";
//             case "feb": return "02";
//             case "mar": return "03";
//             case "apr": return "04";
//             case "may": return "05";
//             case "jun": return "06";
//             case "jul": return "07";
//             case "aug": return "08";
//             case "sep": return "09";
//             case "oct": return "10";
//             case "nov": return "11";
//             case "dec": return "12";
//             default: throw new AssertionError();
//         }
//     }

//     public static String getDay(String day) {
//         StringBuilder sb = new StringBuilder("");

//         for (int i = 0; i < day.length(); i++) {
//             if (Character.isDigit(day.charAt(i)))
//                 sb.append(day.charAt(i));
//         }

//         if (sb.length() == 1)
//             sb.insert(0, "0");

//         return sb.toString();
//     }

//     public static String formatDate(String str) {
//         String[] ans = str.split(" ");

//         return ans[2] + "-" + getMonth(ans[1]) + "-" + getDay(ans[0]);
//     }

//     public static void main(String[] args) {
//         String ans = formatDate("6th Jun 1933");

//         System.out.println("Ans: " + ans);
//     }
// }

// ```

// ## **4. Complexity Analysis**

// Let `n` be the input string length.

// **Time Complexity: O(n)**

// - `split(" ")` → O(n).
// - `getDay()` → O(1), since the day portion has a fixed maximum length.
// - `getMonth()` → O(1), since there are only 12 fixed cases.
// - String concatenation → O(1), since the output has a fixed length.

// Overall: **O(n)**, dominated by splitting the input.

// **Space Complexity: O(n)**

// - String array created by `split()`.
// - StringBuilder used to extract the day.
// - Output string requires additional space.

// ## **5. Important Learning & Patterns**

// | Concept                  | What we learned                          |
// | ------------------------ | ---------------------------------------- |
// | `split(" ")`             | Separating a string into multiple parts  |
// | `Character.isDigit()`    | Extracting only numeric characters       |
// | `StringBuilder.append()` | Building a string character by character |
// | `insert(0, "0")`         | Adding a leading zero                    |
// | `switch`                 | Mapping month abbreviations to numbers   |
// | String concatenation     | Constructing the final result directly   |

// **One important takeaway:** We don't always need to store intermediate results in additional variables or builders. When the required parts are already available, we can directly return the final result.

// Also, `Arrays.toString(ans)` is useful when you want to print the contents of a String array for debugging, rather than getting its default object representation.

// Example:

// ```
// System.out.println(Arrays.toString(ans));
// ```

// Output:

// ```
// [6th, Jun, 1933]
// ```

// **Pattern to remember:** Separate the operations, process each component independently, and combine the results at the end.