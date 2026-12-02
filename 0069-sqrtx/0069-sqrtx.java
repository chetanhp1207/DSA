
class Solution {
    public int mySqrt(int x) {

        int low = 1;
        int high = x;
        int root = 0;

        while (low <= high) {

            int mid =  ( low + high) / 2;

            if (mid <= x / mid) {
                root = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return root;
    }
}
