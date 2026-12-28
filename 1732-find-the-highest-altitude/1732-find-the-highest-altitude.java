import java.util.*;
class Solution {
    public int largestAltitude(int[] gain) {
        ArrayList<Integer> altitude = new ArrayList<>();
        altitude.add(0);
        int current = 0;
        int ans = 0;
        for(int i = 0;i<gain.length;i++){
            if(i == 0){
                current = gain[i];
                altitude.add(current);
            }
            else{
                current = current + gain[i];
                altitude.add(current);
            }
            
        }
        Collections.sort(altitude);
        for(int i = altitude.size()-1;i>altitude.size()-2 ;i--){
            ans = altitude.get(altitude.size()-1);
        }
        return ans;
    }
}