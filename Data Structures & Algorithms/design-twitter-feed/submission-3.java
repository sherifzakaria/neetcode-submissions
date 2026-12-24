class Twitter {
    private final Map<Integer, Set<Integer>> followMap;
    private final Map<Integer, List<int[]>> tweetMap;
    private int time;

    public Twitter() {
        followMap = new HashMap<>();
        tweetMap = new HashMap<>();
        time = 0;
    }

    public void postTweet(int userId, int tweetId) {
        tweetMap.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[] {tweetId, time});
        if (tweetMap.get(userId).size() > 10) {
            tweetMap.remove(0);
        }
        time--;
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Integer> res = new ArrayList<>();
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(Comparator.comparingInt(t -> t[2]));
        if (followMap.containsKey(userId)) {
            for (int followeeId : followMap.get(userId)) {
                if (tweetMap.containsKey(followeeId)) {
                    List<int[]> followeeTweets = tweetMap.get(followeeId);
                    int index = followeeTweets.size() - 1;
                    int tweetId = followeeTweets.get(index)[0];
                    int time = followeeTweets.get(index)[1];
                    maxHeap.offer(new int[] {index, tweetId, time, followeeId});
                }
            }
        }
        if (tweetMap.containsKey(userId)) {
            List<int[]> followeeTweets = tweetMap.get(userId);
            int index = followeeTweets.size() - 1;
            int tweetId = followeeTweets.get(index)[0];
            int time = followeeTweets.get(index)[1];
            maxHeap.offer(new int[] {index, tweetId, time, userId});
        }

        while (res.size() < 10 && maxHeap.size() > 0) {
            int[] tweet = maxHeap.poll();
            int index = tweet[0];
            int tweetId = tweet[1];
            int time = tweet[2];
            int user = tweet[3];
            res.add(tweetId);
            if (index > 0) {
                int[] earlierTweet = tweetMap.get(user).get(index - 1);
                maxHeap.offer(new int[] {index - 1, earlierTweet[0], earlierTweet[1], user});
            }
        }

        return res;
    }

    public void follow(int followerId, int followeeId) {
        followMap.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (followMap.containsKey(followerId))
            followMap.get(followerId).remove(followeeId);
    }
}