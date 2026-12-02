class Solution {
    public int nextGreaterElement(int n) {

        char[] arr = String.valueOf(n).toCharArray();

        int i = arr.length - 2;

        // Step 1: Find the first decreasing element from right
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        if (i < 0) {
            return -1;
        }

        // Step 2: Find the next greater element
        int j = arr.length - 1;

        while (arr[j] <= arr[i]) {
            j--;
        }

        // Step 3: Swap both elements
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        // Step 4: Reverse the remaining digits
        reverse(arr, i + 1, arr.length - 1);

        // Step 5: Convert to long to check overflow
        long result = Long.parseLong(new String(arr));

        if (result > Integer.MAX_VALUE) {
            return -1;
        }

        return (int) result;
    }

    private void reverse(char[] arr, int left, int right) {
        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}