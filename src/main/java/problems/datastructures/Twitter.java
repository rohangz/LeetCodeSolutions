package problems.datastructures;

import java.util.*;

public class Twitter {
    private int timeStamp;
    private final Map<Integer, LinkedList<int []>> tweetMap;
    private final Map<Integer, Set<Integer>> followMap;
    public Twitter() {
        tweetMap = new HashMap<>();
        followMap = new HashMap<>();
        timeStamp=0;
    }
    
    public void postTweet(int userId, int tweetId) {
        LinkedList<int []> tweets = tweetMap.get(userId);
        if (tweets==null) {
            tweets=new LinkedList<>();
            tweetMap.put(userId, tweets);
        }
        tweets.addFirst(new int []{timeStamp++, tweetId});
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> following = followMap.get(userId);
        PriorityQueue<int []> maxHeap = new PriorityQueue<>(new Comparator<>() {
            public int compare(int []o1, int []o2) {
                return o2[0]-o1[0];
            }
        });
        LinkedList<int []> userTweets = tweetMap.get(userId);
        if (userTweets!=null) {
            for (int []tweet : userTweets) {
                maxHeap.offer(tweet);
            }
        }
        if (following!=null) {
            for (Integer f : following) {
                LinkedList<int []> tweets = tweetMap.get(f);
                if (tweets!=null) { 
                    for(int []t : tweets) {
                        maxHeap.offer(t);
                    }
                }
            }
        }
        while(!maxHeap.isEmpty() && result.size()<10) {
            result.add(maxHeap.poll()[1]);
        }
        return result;
    }
    
    public void follow(int followerId, int followeeId) {
        Set<Integer> following = followMap.get(followerId);
        if (following==null) {
            following = new HashSet<>();
            followMap.put(followerId, following);
        }
        following.add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        Set<Integer> following = followMap.get(followerId);
        if (following==null) {
            following = new HashSet<>();
            followMap.put(followerId, following);
        }
        following.remove(followeeId);
    }
}
