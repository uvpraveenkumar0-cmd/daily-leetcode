// class Solution
//  {
//     public boolean isAnagram(String s, String t)
//      {
//         if (s.length() != t.length()) 
//         {
//             return false;
//         }
//          int[] freq = new int[26];
//         for(int i=0;i<s.length();i++)
//         {
//            freq[s.charAt(i) - 'a']++;
//             freq[t.charAt(i) - 'a']--;
//         }
//         for(int count:freq)
//         {
//             if(count!=0)
//             {
//                 return false;
//             }

//         }
//         return true;


//     }
// }
        
    
//SORTING(nlogn)

// class Solution {
//     public boolean isAnagram(String s, String t) {
//         if (s.length() != t.length()) {
//             return false;
//         }

//         char[] sArr = s.toCharArray();
//         char[] tArr = t.toCharArray();

//         Arrays.sort(sArr);
//         Arrays.sort(tArr);

//         return Arrays.equals(sArr, tArr);
//     }
// }

class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }
        int[] count = new int[26];
        for(int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }
        for(int i = 0; i < t.length(); i++) {
            count[t.charAt(i) - 'a']--;
        }
        for(int i = 0; i < 26; i++) {
            if(count[i] != 0) {
                return false;
            }
        }
        return true;
        
    }
}