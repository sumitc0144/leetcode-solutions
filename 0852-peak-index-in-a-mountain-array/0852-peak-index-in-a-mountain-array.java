class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        //brute force
        // int i = 0;
        // while (arr[i] < arr[i + 1])
        //     i++;
        // return i;

        //O(logn)
         int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] < arr[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;

    }
}