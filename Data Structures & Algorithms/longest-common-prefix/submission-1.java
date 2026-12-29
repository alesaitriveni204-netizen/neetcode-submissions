class Solution {
    public String longestCommonPrefix(String[] strs) {
        // int n=strs.length;
        // String s=strs[0];
        // for(int i=0;i<n;i++){
        //     int m=Math.min(s.length(),strs[i].length());
        //     int a=0;
            
        //     while(a<m){
        //         if(s.charAt(a)!=strs[i].charAt(a)){
        //             break;
        //         }
        //         a++;
        //     }
        //     s=strs[0].substring(0,a);
        // }
        // return s;
         for (int i = 0; i < strs[0].length(); i++) {
            for (String s : strs) {
                if (i == s.length() || s.charAt(i) != strs[0].charAt(i)) {
                    return s.substring(0, i);
                }
            }
        }
        return strs[0];
    }
}