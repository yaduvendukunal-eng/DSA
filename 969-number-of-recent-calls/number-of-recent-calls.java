class RecentCounter {
    Queue<Integer> q ;


    public RecentCounter() {
        q=new LinkedList<>();
    }
    
    public int ping(int t) {
        q.add(t);
        int lw= t-3000;
        int hg = t;
        while(t-3000>q.peek() || q.peek()>t){
            q.poll();
        }
        return q.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */