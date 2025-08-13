
/* date:2025-07-31 */

public class TongCheng {
    public static void main(String[] args) {
        int[] test = {5, 7, 7, 8, 8, 10};
        int[] res = search(test, 8);
        System.out.println("[" + res[0] + "," + res[1] + ']');
    }

    public static int[] search(int[] nums, int target) {
        int[] result = {-1, -1};
        if (nums == null || nums.length == 0) {
            return result;
        }
        result[0] = findFirst(nums, target);
        if (result[0] == -1) {
            return result;
        }
        result[1] = findLast(nums, target);
        return result;
    }

    private static int findFirst(int nums[], int target) {
        int left = 0;
        int right = nums.length - 1;
        int first = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] >= target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
            if (nums[mid] == target) {
                first = mid;
            }
        }
        return first;
    }

    private static int findLast(int nums[], int target) {
        int left = 0;
        int right = nums.length - 1;
        int last = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
            if (nums[mid] == target) {
                last = mid;
            }
        }
        return last;
    }
}

