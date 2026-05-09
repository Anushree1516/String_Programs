import java.util.Arrays;

public class Revesrseword {
    public void reverseword(String str){
        String[] st=str.split(" ");
        String result=" ";;
        for(int i= st.length-1;i>=0;i--){
            result+=st[i]+" ";
        }
        System.out.println(result);
    }
}
