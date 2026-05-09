public class CountOccurence {

    public void countOccurence(String str,char target){
        int count=0;
        for(char c:str.toCharArray()){
            if(c== target) count++;
        }
        System.out.println(count);
    }
}
