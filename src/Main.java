import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a string");
        String str=sc.next();
 ReverseString rs= new ReverseString();
 System.out.println(rs.reverse(str));

 Palindrome pr= new Palindrome();
 System.out.println(pr.checkpalindrome(str));

        CountVowandConso count= new CountVowandConso();
        count.checkvowcon(str);
        RemoveDuplicate rd= new RemoveDuplicate();
        rd.remove(str);

        Anagram ar= new Anagram();
        System.out.println(ar.anagram("silent","listen"));

        NonRepeating nn= new NonRepeating();
        System.out.println(nn.nonrepeatin(str));
        Revesrseword rv=new Revesrseword();
        rv.reverseword("hello i am java developerenc");

        CountOccurence ct= new CountOccurence();
        ct.countOccurence("mathematics",'m');
        RoationCheck rr= new RoationCheck();
        System.out.println(rr.rotateCheck("abcde","edcba"));

    }
}