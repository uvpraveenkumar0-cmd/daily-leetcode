class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
    ArrayList<Integer> List= new ArrayList<>();
    for(int bulb:bulbs)
    {
        if(List.contains(bulb))
        {
            List.remove(Integer.valueOf(bulb));
        }
        else
        {
            List.add(bulb);
        }
    }
    Collections .sort(List);
    return List;
    
    }
}