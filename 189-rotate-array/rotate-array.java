// class Solution {
//     public void rotate(int[] nums, int k) {
//         int n = nums.length;
//          k = k % n;
//         // for(int i = 0; i < k; i++){
//         //     int last = nums[n-1];
//         //     for(int j = n - 1; j > 0; j--){
//         //         nums[j] = nums[j-1];
//         //     }
//         //     nums[0] = last;
//         // }
//     }
// }


class Solution {
    public void rotate(int[] nums, int k) {

        int n = nums.length;
        k = k % n;

        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[(i + k) % n] = nums[i];
        }

        for(int i = 0; i < n; i++) {
            nums[i] = arr[i];
        }
    }
}