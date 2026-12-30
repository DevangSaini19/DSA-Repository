class Solution {
    public String removeDuplicates(String s) {
    Stack<Character> st = new Stack<>();
    String a = "";
    for(int i=0;i<s.length();i++) {
        char ch = s.charAt(i);
        if(!st.isEmpty() && ch==st.peek()) {
            st.pop();
        }
        else{
        st.push(ch);
        }
    }
    while(!st.isEmpty()) {
        a+=st.pop();
    }
    String ans = "";
    for(int i=0;i<a.length();i++) {
        ans= a.charAt(i) + ans;
    }
    return ans;
    }
}