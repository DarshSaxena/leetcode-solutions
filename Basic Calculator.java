class Solution {
    public int calculate(String s) {
      int n=s.length();
      Stack<Integer>st=new Stack<>();
      int num=0;
      char sign='+';
      for(int i=0;i<n;i++){
        char ch=s.charAt(i);
        if(ch>='0' && ch<='9'){
            num=num*10+(ch-'0');
        }
        if(ch!=' ' && !Character.isDigit(ch) || i==n-1){
            if(sign =='+'){
                st.push(num);
            }
            if(sign=='-'){
                st.push(-num);
            }
            if(sign=='*'){
                st.push(st.pop()*num);
            }
            if(sign=='/'){
                st.push(st.pop()/num);

            }
            num=0;
            sign=ch;
        }}
        int ans=0;
        while(!st.isEmpty()){
            ans=ans+st.pop();
        }
        return ans;

      }
    }
