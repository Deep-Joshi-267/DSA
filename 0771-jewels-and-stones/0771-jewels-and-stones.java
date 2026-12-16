class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int output = 0;
        for(int i = 0 ;i<jewels.length(); i++){
            char currentJ = jewels.charAt(i);
            for(int j = 0;j<stones.length();j++){
                char currentS = stones.charAt(j);
                if(currentJ == currentS){
                    output += 1;
                }
            }
        }
        return output;
    }
}