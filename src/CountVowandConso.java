

public class CountVowandConso {
    public void checkvowcon(String str){
        int vowels=0;
        int consonants=0;
        for(char c:str.toCharArray()){
            if(c>='a' && c<='z'){
                if("aeiou".indexOf(c)!=-1) {
                    vowels++;
                }
                else{
                    consonants++;
                }
            }
        }
        System.out.println("vowels:"+ vowels+"consonants:"+consonants);
    }
}
