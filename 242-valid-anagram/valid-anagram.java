// class Solution
//  {
//     public boolean isAnagram(String s, String t)
//      {
//         int a =s.length();
//         int b= t.length();
//         if(a!=b)
//         {
//            return false;
//         }
        
      
//     }
// }
// import java.util.Arrays;

class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();

        Arrays.sort(sArr);
        Arrays.sort(tArr);

        return Arrays.equals(sArr, tArr);
    }
}