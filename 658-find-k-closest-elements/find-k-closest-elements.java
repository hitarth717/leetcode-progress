class Solution {

    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int left = 0;
        int right = arr.length - 1;

        while (right - left + 1 > k) {
            int leftDistance = Math.abs(arr[left] - x);
            int rightDistance = Math.abs(arr[right] - x);

            if (leftDistance > rightDistance) {
                left++;
            } else {
                right--;
            }
        }

        List<Integer> window = new ArrayList<>(k);
        for (int index = left; index <= right; index++) {
            window.add(arr[index]);
        }

        return window;
    }
}