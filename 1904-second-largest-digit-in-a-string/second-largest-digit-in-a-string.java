class Solution {
    public int secondHighest(String s) {
        List<Integer> list = new ArrayList<>();
        for(int i=0; i<s.length(); i++){
            if(Character.isDigit(s.charAt(i))) list.add(s.charAt(i) - '0');
        }
        Collections.sort(list);
        for(int i=list.size()-2; i>=0; i--) {
            if(list.get(i) != list.get(i + 1)) return list.get(i);
        }
        return -1;
    }
}