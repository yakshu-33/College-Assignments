
import java.util.HashMap;
import java.util.Arrays;

class Solution {

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};

        System.out.println(Arrays.toString(twoSum(nums, 9)));
    }

    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hm = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int req = target - nums[i];

            if (hm.containsKey(req)) {
                int[] arr = {hm.get(req), i};
                return arr;
            }

            hm.put(nums[i], i);
        }

        return null;
    }
}
