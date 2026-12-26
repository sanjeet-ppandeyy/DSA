class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<bulbs.size(); i++){
            int ele = bulbs.get(i);
           map.put(ele,map.getOrDefault(ele,0)+1);
        }
        List<Integer> ans = new ArrayList<>();
        for (int key : map.keySet()){
            int freq = map.get(key);
            if(freq % 2 != 0) ans.add(key);
        }
        Collections.sort(ans);
        return ans;
    }
}