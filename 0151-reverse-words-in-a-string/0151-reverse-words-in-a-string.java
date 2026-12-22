class Solution {
    public String reverseWords(String s) {
        String opt = s.trim().replaceAll("\\s+"," ");
        String[] arr = opt.split(" ");
        for(int i = 0;i<arr.length/2;i++){
            int first = i;
            int last = arr.length - 1 - i;
            String swap = arr[first];
            arr[first] = arr[last];
            arr[last] = swap;
        }
        String op = String.join(" ",arr);
        return op;
    }
}