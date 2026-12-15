import java.util.*;
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        ArrayList<Boolean> list = new ArrayList<Boolean>();
        int max = Arrays.stream(candies).max().getAsInt();
        for(int i = 0;i<candies.length;i++){
            candies[i] += extraCandies;
            if(candies[i] >= max){
                list.add(true);
            }
            else{
                list.add(false);
            }
        }
        return list;
    }
}