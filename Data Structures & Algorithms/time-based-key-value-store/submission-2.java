class TimeMap {
    private record Time(String value, int timestamp) {}
    private Map<String, List<Time>> timeMap;

    public TimeMap() {
        this.timeMap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        this.timeMap.computeIfAbsent(key, k -> new ArrayList<>()).add(new Time(value, timestamp));
    }
    
    public String get(String key, int timestamp) {
        if (!this.timeMap.containsKey(key)) return "";

        List<Time> times = this.timeMap.get(key);

        int l = 0, r = times.size() - 1, m = 0;

        while (l <= r) {
            m = l + (r - l) / 2;

            Time midTime = times.get(m);

            if (midTime.timestamp() == timestamp) return midTime.value();

            if (midTime.timestamp() > timestamp) {
                r = m - 1;
            } else {
                l = m + 1;
            }
        }

        while(m >= 0 && times.get(m).timestamp() > timestamp) {
            m --;
        }

        return m < 0 ? "" : times.get(m).value();
    }
}
