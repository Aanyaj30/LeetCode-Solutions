// ==========================================================
// 923. 3Sum With Multiplicity
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 71 ms (Beats 17%)
// Memory     : 45.2 MB (Beats 44%)
// Link       : https://leetcode.com/problems/3sum-with-multiplicity/
// ==========================================================

class Solution {
    public int threeSumMulti(int[] arr, int target) {

        Arrays.sort(arr);
        long count = 0;
        int i = 0;
        int n = arr.length;
        int MOD = 1000000007;

        while(i < n-2){
            int j = i+1;
            int k = n-1;

            while(j < k){
                int sum = arr[i] + arr[j] + arr[k];

                if(sum == target){

                    if(arr[j] == arr[k]){
                        int m = k - j + 1;
                        count += (long) m*(m-1)/2;
                        break;
                    }else{
                        int p = 1;
                        int q = 1;
                        while(j+1 < k && arr[j] == arr[j+1]){
                            p++;
                            j++;
                        }
                        while(j < k-1 && arr[k-1] == arr[k]){
                            q++;
                            k--;
                        }
                        count += (long) p*q;

                        j++;
                        k--;
                    }
                }else if(sum < target){
                    j++;
                }else{
                    k--;
                }
                count %= MOD;
            }

            i++;
        }
        return (int) (count % MOD);
    }
}