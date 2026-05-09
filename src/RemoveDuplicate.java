import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicate {

    public void remove(String str){
        Set<Character> st = new LinkedHashSet<>();
        for(char c:str.toCharArray()){
            st.add(c);
        }
        StringBuilder sb= new StringBuilder();
        for(char c:st) sb.append(c);
        System.out.println(sb);
    }
}
