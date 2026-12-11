class Solution {
    public boolean checkString(String s) {
        int count = 0;
        for(int i=0;i<s.length();i++) {
            if(s.charAt(i)=='a') {
                count++;
            }
        }
        for(int i=0;i<s.length();i++) {
            if(s.charAt(i)=='a') {
                count--;
            }
            else if(s.charAt(i)=='b' && count!=0) {
                return false;
            }
        }
        return true;
    }
}