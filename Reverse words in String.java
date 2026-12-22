class Solution {
    public String reverseWords(String s) {
        String words[]=s.trim().split("\\s+");
        int n=words.length;
        int k=0;
        String neww[]=new String[n];
        for(int i=n-1;i>=0;i--){
           neww[k]=words[i];
           k++;
        }
        return String.join(" ",neww);
    }
}
