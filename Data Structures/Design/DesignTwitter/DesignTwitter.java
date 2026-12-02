// LeetCode 355 - Design Twitter
// Category: Design
// On LeetCode, paste from the "class" line down (leave out package/import lines).

/*
Design a simplified Twitter where users can post tweets, follow and unfollow each other, and see the 10 most recent tweets in their news feed.

Implement the Twitter class:
- Twitter(): initializes the object.
- void postTweet(int userId, int tweetId): user userId posts a new tweet with ID tweetId. Every call uses a unique tweetId.
- List<Integer> getNewsFeed(int userId): returns the IDs of the 10 most recent tweets in the user's news feed, from most recent to least recent. The feed contains tweets posted by the user themselves and by users they follow.
- void follow(int followerId, int followeeId): followerId starts following followeeId.
- void unfollow(int followerId, int followeeId): followerId stops following followeeId.

Example

Input:  ["Twitter", "postTweet", "getNewsFeed", "follow", "postTweet", "getNewsFeed", "unfollow", "getNewsFeed"]
        [[], [1, 5], [1], [1, 2], [2, 6], [1], [1, 2], [1]]
Output: [null, null, [5], null, null, [6, 5], null, [5]]

Explanation:
postTweet(1, 5)     # user 1 posts tweet 5
getNewsFeed(1) -> [5]
follow(1, 2)        # user 1 follows user 2
postTweet(2, 6)     # user 2 posts tweet 6
getNewsFeed(1) -> [6, 5]
unfollow(1, 2)
getNewsFeed(1) -> [5]

Constraints

1 ≤ userId, followerId, followeeId ≤ 500
0 ≤ tweetId ≤ 10⁴
All tweet IDs are unique.
At most 3 * 10⁴ calls in total.
A user never follows themselves.
*/

package Design.DesignTwitter;

import java.util.*;

class Twitter {
    public Twitter() {
        // TODO
    }

    public void postTweet(int userId, int tweetId) {
        // TODO
    }

    public List<Integer> getNewsFeed(int userId) {
        return new ArrayList<>(); // TODO
    }

    public void follow(int followerId, int followeeId) {
        // TODO
    }

    public void unfollow(int followerId, int followeeId) {
        // TODO
    }
}
