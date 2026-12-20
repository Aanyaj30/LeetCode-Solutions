// ==========================================================
// 950. Reveal Cards In Increasing Order
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 7 ms (Beats 97%)
// Memory     : 45.5 MB (Beats 13%)
// Link       : https://leetcode.com/problems/reveal-cards-in-increasing-order/
// ==========================================================

class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        int n = deck.length;
        Queue<Integer> queue = new LinkedList<>();

        for(int i=0; i<n; i++){
            queue.add(i);
        }
        int result[] = new int[n];
        for(int card:deck){
            int index = queue.poll();
            result[index] = card;
            if(!queue.isEmpty()){
                queue.add(queue.poll());
            }
        }
        return result;
    }
}