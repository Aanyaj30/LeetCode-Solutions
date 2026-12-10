// ==========================================================
// 239. Sliding Window Maximum
// Difficulty : Hard
// Language   : Java
// Solution   : #1
// Runtime    : 28 ms (Beats 91%)
// Memory     : 143 MB (Beats 75%)
// Link       : https://leetcode.com/problems/sliding-window-maximum/
// ==========================================================

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int result[] = new int[n-k+1];
        int start = 0, end = 0;
        Deque<Integer> deque = new ArrayDeque<>();
        int resultIndex = 0;

        for(; end<n; end++){
            while(!deque.isEmpty() && nums[deque.peekLast()] <= nums[end]){
                deque.pollLast();
            }
            deque.addLast(end);

            if(end-start+1 == k){
                result[resultIndex++] = nums[deque.peekFirst()];
                if(deque.peekFirst() == start){
                    deque.pollFirst();
                }
                start+=1;
            }
        }
        return result;
    }
}