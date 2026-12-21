import java.util.*;
class Solution {
    public void reverseString(char[] s) {

        for(int i =0;i<s.length/2;i++){
            int f = i;
            int l = s.length - 1 - i;
            char swap = s[f];
            s[f] = s[l];
            s[l] = swap;
        }
    }
}