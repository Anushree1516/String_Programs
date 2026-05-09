import java.util.Arrays;

public class Anagram {
    public boolean anagram(String str1,String str2){
        if(str1.length()!=str2.length()) return false;
       char[] st1=str1.toLowerCase().toCharArray();
       char[] st2=str2.toLowerCase().toCharArray();
        Arrays.sort(st1);
        Arrays.sort(st2);
       return Arrays.equals(st1,st2);

    }
}
