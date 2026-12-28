class Solution {
    public void reverseString(char[] s) {
       int i =0, j = s.length-1;
       for(;i<j;i++,j--){
        char ch = s[i];
        s[i] = s[j];
        s[j] = ch;
       } 
    }
}