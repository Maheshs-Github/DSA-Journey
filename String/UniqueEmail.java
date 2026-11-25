import java.util.HashSet;

public class UniqueEmail {
  public static int noOfUniqueMails(String[] mails){
    // ArrayList<String> a=new ArrayList<>();
    HashSet<String> h=new HashSet<>();
    StringBuilder s=new StringBuilder();
    for(String mail: mails){
      String[] splitedMail=mail.split("@");
      String localName=splitedMail[0];
      String domainName=splitedMail[1];
      
      for(int i=0;i<localName.length();i++){
        if(localName.charAt(i)=='.')
          continue;
        if(localName.charAt(i)=='+')
          break;
        s.append(localName.charAt(i));
      }
          System.out.println("s: "+s);
      s.append('@'+domainName);
      // if(!(a.contains(s.toString())))
      // a.add(s.toString());
      if(!h.contains(s.toString()))
        h.add(s.toString());
      s.setLength(0);
    }
    return h.size();
  }

    public static void main(String[] args) {
    // int ans=noOfUniqueMails(new String[]{"test.email+alex@leetcode.com","test.e.mail+bob.cathy@leetcode.com","testemail+david@lee.tcode.com"});//2
    // int ans=noOfUniqueMails(new String[]{"a@leetcode.com","b@leetcode.com","c@leetcode.com"});//3
    int ans=noOfUniqueMails(new String[]{"test.email+alex@leetcode.com","test.email.leet+alex@code.com"});//2


    System.out.println("Ans: "+ans);
    
  }
  
}


// 
// 
// 
// # **929. Unique Email Addresses – Notes**

// ## **1. Understanding the Problem**

// We are given an array of email addresses. We need to find how many **unique email addresses actually receive emails** after applying the given rules.

// Every email has two parts:

// ```
// localName@domainName
// ```

// For example:

// ```
// alice.z+name@gmail.com
// ```

// - Local name: `alice.z+name`
// - Domain name: `gmail.com`

// There are two rules:

// **Rule 1: Local name**

// - Remove all `.` (periods).
// - Ignore everything after the first `+`, including the `+`.

// **Rule 2: Domain name**

// - Keep it exactly as it is.
// - Do not remove dots or ignore plus signs.

// **Important:** We don't need to validate whether an email is valid. We only need to normalize the addresses and count the unique results.

// ## **2. Approach – Separation of Operations**

// Our approach is to process each email individually, normalize its local name, combine it with the domain, and store only unique addresses.

// ### **Step 1: Traverse the email array**

// ```
// for(String mail : mails)
// ```

// We use an enhanced for loop to process every email.

// For each iteration, `mail` represents one complete email address.

// ### **Step 2: Separate local name and domain**

// ```
// String[] splitedMail = mail.split("@");

// String localName = splitedMail[0];
// String domainName = splitedMail[1];
// ```

// We use `split("@")` to separate the email into two parts.

// Example:

// ```
// test.email+alex@leetcode.com
// ```

// | Index | Value             |
// | ----- | ----------------- |
// | 0     | `test.email+alex` |
// | 1     | `leetcode.com`    |

// Now we can independently process the local name and domain.

// ### **Step 3: Process the local name**

// ```
// for(int i = 0; i < localName.length(); i++) {

//     if(localName.charAt(i) == '.')
//         continue;

//     if(localName.charAt(i) == '+')
//         break;

//     s.append(localName.charAt(i));
// }
// ```

// This is the main logic of the problem.

// We traverse the local name character by character.

// **Condition 1: Period (**`.`**)**

// ```
// if(localName.charAt(i) == '.')
//     continue;
// ```

// If we encounter a period, skip that character and move to the next iteration.

// **Condition 2: Plus (**`+`**)**

// ```
// if(localName.charAt(i) == '+')
//     break;
// ```

// If we encounter a plus sign, stop traversing the local name because everything after it must be ignored.

// **Otherwise:**

// ```
// s.append(localName.charAt(i));
// ```

// Append the character to our StringBuilder.

// Example:

// `test.email+alex`

// | Character | Operation | StringBuilder |
// | --------- | --------- | ------------- |
// | t         | Append    | t             |
// | e         | Append    | te            |
// | s         | Append    | tes           |
// | t         | Append    | test          |
// | .         | Skip      | test          |
// | e         | Append    | teste         |
// | m         | Append    | testem        |
// | a         | Append    | testema       |
// | i         | Append    | testemai      |
// | l         | Append    | testemail     |
// | +         | Break     | testemail     |

// Final local name: `testemail`

// ### **Step 4: Append the domain**

// ```
// s.append('@' + domainName);
// ```

// We append `@` and the original domain name.

// Result:

// ```
// testemail@leetcode.com
// ```

// Notice that we haven't modified the domain at all.

// ### **Step 5: Check for unique emails**

// ```
// if(!a.contains(s.toString()))
//     a.add(s.toString());
// ```

// We use an ArrayList to store the normalized email addresses.

// - `contains()` checks whether the email already exists.
// - If it doesn't exist, we add it.
// - If it already exists, we skip it.

// Finally:

// ```
// s.setLength(0);
// ```

// We clear the StringBuilder before processing the next email.

// This is important because we reuse the same StringBuilder for every email.

// ## **3. Complete Code**

// ```

// import java.util.ArrayList;

// public class UniqueEmail {

//     public static int noOfUniqueMails(String[] mails) {

//         ArrayList<String> a = new ArrayList<>();
//         StringBuilder s = new StringBuilder();

//         for(String mail : mails) {

//             String[] splitedMail = mail.split("@");

//             String localName = splitedMail[0];
//             String domainName = splitedMail[1];

//             for(int i = 0; i < localName.length(); i++) {

//                 if(localName.charAt(i) == '.')
//                     continue;

//                 if(localName.charAt(i) == '+')
//                     break;

//                 s.append(localName.charAt(i));
//             }

//             s.append('@' + domainName);

//             if(!a.contains(s.toString()))
//                 a.add(s.toString());

//             s.setLength(0);
//         }

//         return a.size();
//     }
// }

// ```

// ## **4. Dry Run**

// Input:

// ```
// new String[]{
//     "test.email+alex@leetcode.com",
//     "test.e.mail+bob.cathy@leetcode.com",
//     "testemail+david@lee.tcode.com"
// }
// ```

// | Original email                       | Normalized email          |
// | ------------------------------------ | ------------------------- |
// | `test.email+alex@leetcode.com`       | `testemail@leetcode.com`  |
// | `test.e.mail+bob.cathy@leetcode.com` | `testemail@leetcode.com`  |
// | `testemail+david@lee.tcode.com`      | `testemail@lee.tcode.com` |

// Our ArrayList:

// ```
// [
//   testemail@leetcode.com,
//   testemail@lee.tcode.com
// ]
// ```

// Output: 2

// ## **5. Complexity Analysis**

// Let:

// - `n` = number of emails.
// - `m` = maximum length of an email.

// **Time Complexity: O(n × m²) worst case**

// Let's understand why:

// - Outer enhanced for loop → O(n).
// - `split("@")` → O(m).
// - Traversing the local name → O(m).
// - `StringBuilder.append()` → amortized O(1) per character.
// - `s.toString()` → O(m).
// - `ArrayList.contains()` → O(n) comparisons, with string comparison potentially taking O(m).

// Therefore, in the worst case, checking duplicates across the ArrayList costs O(n × m) per email.

// Overall: **O(n × m + n² × m)**, commonly expressed as O(n² × m) when n is the dominant variable.

// **Space Complexity: O(n × m)**

// - ArrayList stores the normalized unique email addresses.
// - StringBuilder stores the current normalized email.
// - Split creates intermediate strings.

// ## **6. New Patterns & Concepts Learned**

// These are the concepts worth carrying into future string problems.

// | Concept           | How we used it                     |
// | ----------------- | ---------------------------------- |
// | Enhanced for loop | `for(String mail : mails)`         |
// | `split("@")`      | Separating local name and domain   |
// | `continue`        | Skipping periods                   |
// | `break`           | Stopping at the first plus sign    |
// | StringBuilder     | Constructing normalized email      |
// | `toString()`      | Converting StringBuilder to String |
// | `contains()`      | Checking duplicates                |
// | `setLength(0)`    | Reusing StringBuilder              |
// | `ArrayList`       | Storing unique results             |

// ## **7. Important Learning –&#x20;**`break`**&#x20;vs&#x20;**`continue`

// This problem gives us a nice example of using both.

// **continue**

// Skip current iteration

// When we encounter `.`, skip it but continue checking the remaining characters.

// **break**

// Exit the loop

// When we encounter `+`, stop checking the local name completely.

// ## **8. What can we reuse in other problems?**

// Three particularly useful patterns:

// 1. **String normalization:** Modify strings according to specific rules before comparing them.
// 2. **Group separation:** Use `split()` to separate different components of a string.
// 3. **Duplicate detection:** Use `contains()` or a `HashSet` to identify unique elements.

// One improvement to remember: your ArrayList approach is correct, but `contains()` takes linear time. A `HashSet` can make duplicate checking much faster on average.

// For LeetCode, using a `HashSet` would give an average time complexity of **O(n × m)**.

// **Main takeaway:** Sometimes two strings that look different can represent the same logical value. Normalize them first, then compare them.

// That's the central idea behind this problem.