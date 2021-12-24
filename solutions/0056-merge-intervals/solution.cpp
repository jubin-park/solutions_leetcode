bool compare(const vector<int>& lhs, const vector<int>& rhs)
{
    assert(lhs.size() == 2);
    assert(rhs.size() == 2);

    if (lhs[0] == rhs[0])
    {
        return lhs[1] < rhs[1];
    }
    return lhs[0] < rhs[0];
}

class Solution
{
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals)
    {
        sort(intervals.begin(), intervals.end(), compare);
        
        vector<vector<int>> answers;
        answers.reserve(intervals.size());
        
        answers.emplace_back(intervals[0]);
        
        for (int i = 1; i < intervals.size(); ++i)
        {
            vector<int>& prev = answers[answers.size() - 1];
            vector<int>& cur = intervals[i];
            
            if (prev[0] <= cur[0] && cur[0] <= prev[1])
            {
                prev[1] = std::max(prev[1], cur[1]);
            }
            else
            {
                answers.emplace_back(cur);
            }
        }
        
        return answers;
    }
};
