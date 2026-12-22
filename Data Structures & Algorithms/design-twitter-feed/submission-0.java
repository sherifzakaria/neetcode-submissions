class Twitter {
    private long timestamp = 0;
    private final Map<Integer, Set<Integer>> followers;
    private final Map<Integer, PriorityQueue<long[]>> newsfeed;

    public Twitter() {
        followers = new HashMap<>();
        newsfeed = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        long now = timestamp++;
        newsfeed
            .computeIfAbsent(userId, k -> new PriorityQueue<>((a, b) -> Long.compare(a[2], b[2])))
            .offer(new long[] {userId, tweetId, now});
        Set<Integer> users = followers.get(userId);
        if (users != null) {
            for (int followerId : users) {
                PriorityQueue<long[]> userNewsfeed = newsfeed.get(followerId);
                userNewsfeed.offer(new long[] {userId, tweetId, now});
            }
        }
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<long[]> tweets = newsfeed.get(userId);
        if (tweets == null) {
            return new ArrayList<>();
        }
        List<Integer> res = new LinkedList<>();
        PriorityQueue<long[]> tweetsCopy = new PriorityQueue<>(tweets);
        while (!tweetsCopy.isEmpty()) {
            if (tweetsCopy.size() > 10) {
                tweetsCopy.poll();
            } else {
                res.add(0, (int) tweetsCopy.poll()[1]);
            }
        }
        return res;
    }

    public void follow(int followerId, int followeeId) {
        if (followers.get(followeeId) != null && followers.get(followeeId).contains(followerId)) {
            return;
        }
        followers.computeIfAbsent(followeeId, k -> new HashSet<>()).add(followerId);
        PriorityQueue<long[]> tweets = newsfeed.get(followeeId);
        PriorityQueue<long[]> userNewsfeed = newsfeed.getOrDefault(
            followerId, new PriorityQueue<>((a, b) -> Long.compare(a[2], b[2])));
        newsfeed.putIfAbsent(followerId, userNewsfeed);

        if (tweets != null) {
            for (long[] tweet : tweets) {
                if (tweet[0] == followeeId) {
                    userNewsfeed.offer(tweet);
                }
            }
        }
    }

    public void unfollow(int followerId, int followeeId) {
        if (followers.get(followeeId) == null) {
            return;
        }
        followers.get(followeeId).remove(followerId);
        PriorityQueue<long[]> tweets = newsfeed.get(followerId);
        if (tweets != null) {
            tweets.removeIf(tweet -> tweet[0] == followeeId);
        }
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