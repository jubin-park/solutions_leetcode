class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        vector<int> pair;
        pair.reserve(nums.size());

        for (int x = 0; x < nums.size() - 1; ++x) {
            for (int y = x + 1; y < nums.size(); ++y) {
                if (nums[x] + nums[y] == target) {
                    pair.push_back(x);
                    pair.push_back(y);
                    break;
                }
            }
        }

        return pair;
    }
};
