import java.util.ArrayList;

public class UniqueEmail {
  public static int noOfUniqueMails(String[] mails){
    ArrayList<String> a=new ArrayList<>();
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
      if(!(a.contains(s.toString())))
      a.add(s.toString());
      s.setLength(0);
          System.out.println("a: "+a);
    }
    return a.size();
  }

    public static void main(String[] args) {
    // int ans=NoOfDiffNums("a123bc34d8ef34");//3
    // int ans=NoOfDiffNums("leet1234code234");//2
    // int ans=noOfUniqueMails(new String[]{"test.email+alex@leetcode.com","test.e.mail+bob.cathy@leetcode.com","testemail+david@lee.tcode.com"});//2
    // int ans=noOfUniqueMails(new String[]{"a@leetcode.com","b@leetcode.com","c@leetcode.com"});//3
    int ans=noOfUniqueMails(new String[]{"test.email+alex@leetcode.com","test.email.leet+alex@code.com"});//3


    System.out.println("Ans: "+ans);
    
  }
  
}
