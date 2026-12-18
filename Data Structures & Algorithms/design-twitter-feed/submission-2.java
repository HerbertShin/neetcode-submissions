class Twitter {
    private record Tweet(int userId, int postId, int time) {}
    
    private PriorityQueue<Tweet> feed;
    private Map<Integer, Set<Integer>> followingMap;
    private int timestamp;

    public Twitter() {
        this.feed = new PriorityQueue<>((a, b) -> Integer.compare(b.time(), a.time()));
        this.followingMap = new HashMap<>();
        this.timestamp = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        feed.add(new Tweet(userId, tweetId, timestamp++));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feedIds = new ArrayList<>();
        Queue<Tweet> refillQueue = new ArrayDeque<>();

        followingMap.computeIfAbsent(userId, k -> new HashSet<>()).add(userId);
        Set<Integer> following = followingMap.get(userId);

        while (!feed.isEmpty() && feedIds.size() < 10) {
            Tweet tweet = feed.poll();
            
            if (following.contains(tweet.userId())) {
                feedIds.add(tweet.postId());
            }

            refillQueue.add(tweet);
        }

        while (!refillQueue.isEmpty()) {
            feed.add(refillQueue.poll());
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