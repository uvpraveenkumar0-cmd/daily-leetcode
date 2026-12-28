// class Solution {
//     public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
//     ArrayList<Integer> List= new ArrayList<>();
//     for(int bulb:bulbs)
//     {
//         if(List.contains(bulb))
//         {
//             List.remove(Integer.valueOf(bulb));
//         }
//         else
//         {
//             List.add(bulb);
//         }
//     }
//     Collections .sort(List);
//     return List;
    
//     }
// }

// optimization using the hashset 
// class Solution {
//     public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
//        Set<Integer> setBulb = new HashSet<>();
//        for(int bulb :bulbs)
//     {
//         if(!setBulb.add(bulb))
//         {
//             setBulb.remove(bulb);
//         }

//     }
//       ArrayList<Integer> List= new ArrayList<>(setBulb); // pasaing set 
//       Collections.sort(List);
//       return List;
    
//     }
// }


class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[101]; // tracks bulbs 1 to 100

        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb]; // toggle on/off in O(1)
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i); // naturally sorted
            }
        }

        return result;
    }
}