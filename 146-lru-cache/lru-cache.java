class LRUCache extends LinkedHashMap<Integer, Integer> {
    private final int capacite;

    public LRUCache(int capacite) {
        super(capacite, 0.75f, true);
        this.capacite = capacite;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
        return size() > capacite;
    }

    public int get(int key) {
        return super.getOrDefault(key, -1);
    }

    public void put(int key, int value) {
        super.put(key, value);
    }
}