class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < bulbs.size(); i++) {
            map.put(bulbs.get(i), map.getOrDefault(bulbs.get(i), 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int key = entry.getKey();
            int value = entry.getValue();

            if(value % 2 != 0) {
                list.add(key);
            }
        }

        Collections.sort(list);
        return list;
    }
}