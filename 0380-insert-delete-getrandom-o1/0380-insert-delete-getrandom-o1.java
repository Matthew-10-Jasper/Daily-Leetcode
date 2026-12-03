class RandomizedSet {
    Set<Integer> s = new HashSet<>();
    public RandomizedSet() {
        
    }
    
    public boolean insert(int val) {
        if(s.add(val)){
            return true;
        }
        else{
            return false;
        }
    }
    
    public boolean remove(int val) {
        if(s.remove(val)){
            return true;
        }
        else{
            return false;
        }
    }
    
    public int getRandom() {
        List<Integer> arr = new ArrayList<>(s);
        Random rand = new Random();
        int r = arr.get(rand.nextInt(arr.size()));
        return r;
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */