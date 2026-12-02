package Hashing;

import java.util.HashSet;
//in this question we have a strict limitation of time complexity, it can't exceed O(n)
// brute force approach could be taking each element one by one and checking if element+1 exists in a while loop
// but this will have n^2 time complexity
// optimised approach will be to use a hashset
// to make sure the time complexity doesn't exceed O(n), we will try not to iterate on each and every element in nested loops
// first try to find if the element is the start of the sequence or not(for this if the element is n then n-1 shouldn't exist)
// check if n+1 exists for the element, increase the sequence count and increase the element by 1, and keep checking until there is no n+1 anymore in the set
// each time we get inside the loop we will reset the sequence to 1 so that previous calculations don't affect next cycle
//store the answer in a answer variable by using Math.max, it will give us the longest sequence that we found, if we dont put math.max then answer will be overwritten and we will get wrong value


class LongestConsecutiveSequence {
    public static int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num: nums){
            set.add(num);
        }

        int answer = 0;
        for(int num : set) {
            // Check if this is the starting element
            if(!set.contains(num - 1)) {

                int sequence = 1;

                while(set.contains(num + 1)) {
                    sequence++;
                    num++;
                }

                answer = Math.max(answer, sequence);
            }
        }
        return answer;
    }

    public static void main(String[] args) {
        int [] arr = {100, 4, 200, 2, 3,1};
        int sequence = longestConsecutive(arr);
        System.out.println(sequence);
    }
}