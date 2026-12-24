// class Solution {
//     public int numJewelsInStones(String jewels, String stones) 
//     {
//         int count = 0;

//         for (int i = 0; i < stones.length(); i++)
//          {
//             char stone = stones.charAt(i);
//             for (int j = 0; j < jewels.length(); j++) 
//             {
//                 if (stone == jewels.charAt(j)) 
//                 {
//                     count++;
//                      break; 
//                 }
                    
//             }
//         }

//         return count;
//     }
// }



// optimal solution
// import java.util.HashSet;
// import java.util.Set;

// class Solution {
//     public int numJewelsInStones(String jewels, String stones) {
//         Set<Character> jewelSet = new HashSet<>();
//         for (int i = 0; i < jewels.length(); i++) {
//             jewelSet.add(jewels.charAt(i));
//         }

//         int count = 0;
//         for (int i = 0; i < stones.length(); i++) {
//             if (jewelSet.contains(stones.charAt(i))) {
//                 count++;
//             }
//         }

//         return count;
//     }
// }


class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        boolean[] isJewel = new boolean[128];
        for (int i = 0; i < jewels.length(); i++) {
            isJewel[jewels.charAt(i)] = true;
        }

        int count = 0;
        for (int i = 0; i < stones.length(); i++) {
            if (isJewel[stones.charAt(i)]) {
                count++;
            }
        }

        return count;
    }
}