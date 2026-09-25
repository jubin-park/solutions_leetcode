class Solution {
    public List<List<Integer>> permute(final int[] nums) {
        final int size = factorial(nums.length);
        List<List<Integer>> permutations = new ArrayList<>(size);
        int[] scratch = new int[nums.length];

        for (int i = scratch.length - 1; i >= 0; --i) {
            scratch[i] = nums[i];
        }
        permuteRecursive(nums, scratch, permutations, 0);

        return permutations;
    }

    private static void permuteRecursive(final int[] nums, final int[] scratch, final List<List<Integer>> permutations,
                                         final int depth) {
        if (depth >= nums.length) {
            final List<Integer> subPermutations = new ArrayList<>(nums.length);
            for (int num : scratch) {
                subPermutations.add(num);
            }
            permutations.add(subPermutations);
            return;
        }

        for (int i = depth; i < nums.length; ++i) {
            final boolean bSwappable = (depth != i);
            if (bSwappable) {
                swap(scratch, depth, i);
            }
            permuteRecursive(nums, scratch, permutations, depth + 1);
            if (bSwappable) {
                swap(scratch, depth, i);
            }
        }
    }

    private static void swap(final int[] nums, final int x, final int y) {
        final int temp = nums[x];
        nums[x] = nums[y];
        nums[y] = temp;
    }

    private static int factorial(final int num) {
        if (num <= 1) {
            return 1;
        }
        return num * factorial(num - 1);
    }
}
