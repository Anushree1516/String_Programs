public class RoationCheck {
    public boolean rotateCheck(String st1,String st2) {
        if (st1.length() != st2.length()) {
            return false;
        }
        int i = 0;
        int j = st2.length() - 1;
        if (st1.charAt(i) != st2.charAt(j)) {
            return false;
        }
        i++;
        j--;

        return true;
    }

}
