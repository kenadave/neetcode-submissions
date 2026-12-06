class TimeMap {
    record Entry(int timestamp, String value){}
    Map<String,List<Entry>> mp;
    public TimeMap() {
        this.mp = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<Entry> lst = mp.getOrDefault(key, new ArrayList<>());
        lst.add(new Entry(timestamp,value));
        mp.put(key,lst);
    }
    
    public String get(String key, int timestamp) {
        if(!mp.containsKey(key))return "";
        List<Entry> lst = mp.get(key);
        int left = 0;
        int right = lst.size() - 1;
        String ans = "";
        while(left<=right){
            int mid = left + (right - left)/2;
            if(lst.get(mid).timestamp() <= timestamp)   {
                ans = lst.get(mid).value();
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return ans;
    }
}
