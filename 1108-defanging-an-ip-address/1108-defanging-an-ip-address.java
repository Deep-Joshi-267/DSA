import java.util.*;
class Solution {
    public String defangIPaddr(String address) {
        String last = address.replace(".","[.]");;
        return last;
    }
}