class Solution {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder(s);
        for(int i = 0;i<sb.length(); i++){
            if(sb.charAt(i) == '*'){
                i -= 1;
                sb.delete(i, i + 2);
                i -= 1;
            }
        }
        return sb.toString();
    }
}