class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new StringBuilder(s);
        String ssb = " ";
        String ans = " ";
        for(int i = 0 ;i<sb.length()/2; i++){
            int f = i;
            int l = sb.length() - 1 - i;
            char first = sb.charAt(f);
            char last = sb.charAt(l);
            sb.setCharAt(f,last);
            sb.setCharAt(l,first);
            ssb = sb.toString();
        }
        String[] arr = ssb.split(" ");
        for(int j = 0;j<arr.length/2;j++){
            int firsta = j;
            int lasta = arr.length - 1 - j;
            String swap = arr[firsta];
            arr[firsta] = arr[lasta];
            arr[lasta] = swap;
        }
        ans = String.join(" ",arr);
        return ans;
    }
}