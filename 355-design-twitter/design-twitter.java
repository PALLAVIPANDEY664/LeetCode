class Twitter {
    private int time = 0;
    private Map<Integer, Set<Integer>> following = new HashMap<>();
    private Map<Integer, List<int[]>> tweets = new HashMap<>();
    // public Twitter() {
        
    // }
    
    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, x-> new ArrayList<>()).add(new int[]{time++, tweetId});
    }
    
    public List<Integer> getNewsFeed(int userId) {
        Set<Integer> users = new HashSet<>(following.getOrDefault(userId, new HashSet<>()));
        users.add(userId);
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b)-> a[0] - b[0]);
        for(int u: users){
            for(int[] t: tweets.getOrDefault(u, new ArrayList<>())){
                pq.offer(t);
                if(pq.size() > 10)pq.poll();
            }
        }
        LinkedList<Integer> feed = new LinkedList<>();
        while(!pq.isEmpty())feed.addFirst(pq.poll()[1]);
        return feed;
    }
    
    public void follow(int followerId, int followeeId) {
        following.computeIfAbsent(followerId, x-> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(following.containsKey(followerId))following.get(followerId).remove(followeeId);
    }
}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */