class Twitter {
    private record Tweet(int postId, int time, Tweet next) {}
    
    private Map<Integer, Tweet> tweetMap;
    private Map<Integer, Set<Integer>> followingMap;
    private int timestamp;

    public Twitter() {
        this.followingMap = new HashMap<>();
        this.tweetMap = new HashMap<>();
        this.timestamp = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        Tweet current = tweetMap.get(userId);
        tweetMap.put(userId, new Tweet(tweetId, timestamp++, current));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feedIds = new ArrayList<>();
        PriorityQueue<Tweet> feed = new PriorityQueue<>((t1, t2) -> Integer.compare(t2.time(), t1.time()));

        followingMap.computeIfAbsent(userId, k -> new HashSet<>()).add(userId);

        for (Integer followeeId : followingMap.get(userId)) {
            Tweet head = tweetMap.get(followeeId);

            if (head != null) {
                feed.add(head);
            }
        }

        while (!feed.isEmpty() && feedIds.size() < 10) {
            Tweet curr = feed.poll();

            feedIds.add(curr.postId());

            if (curr.next() != null) feed.add(curr.next());
        }

        return feedIds;
    }
    
    public void follow(int followerId, int followeeId) {
        followingMap.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (followerId == followeeId || !followingMap.containsKey(followerId)) return;

        followingMap.get(followerId).remove(followeeId);
    }
}