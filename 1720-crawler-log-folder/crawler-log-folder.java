class Solution {
    public int minOperations(String[] logs) {
        Stack<String> st=new Stack<>();
        for(int i=0;i<logs.length;i++)
        {
            String ch=logs[i];
            if(ch.equals("../")){
                if(!st.isEmpty()){
                    st.pop();
                }
            }
            else if(!ch.equals("./")){
                st.push(ch);
            }
        }
        return st.size();
    }
}