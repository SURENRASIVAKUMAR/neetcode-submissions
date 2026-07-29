class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
         char[] a = s.toCharArray();
        char[] b = t.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a, b);
        // for(int i=0;i<s.length();i++){
        //     char ch=s.charAt(i);
        //     if(ch==t){
        //         return true;
        //     }
        //     else{
        //         return false;
        //     }
        } 
    }

