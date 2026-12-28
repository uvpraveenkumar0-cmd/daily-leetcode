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
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       Set<Integer> setBulb = new HashSet<>();
       for(int bulb :bulbs)
    {
        if(!setBulb.add(bulb))
        {
            setBulb.remove(bulb);
        }

    }
      ArrayList<Integer> List= new ArrayList<>(setBulb); // pasaing set 
      Collections.sort(List);
      return List;
    
    }
}