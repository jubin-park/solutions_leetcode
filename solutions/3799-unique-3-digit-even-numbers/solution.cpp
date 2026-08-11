class Solution {
public:
    int totalNumbers(vector<int>& digits)
    {
        bool visited[1000] = {false};
        int count = 0;
        int size = digits.size();
        
        for (int x = size - 1; x >= 0; --x)
        {
            if (digits[x] == 0)
            {
                continue;
            }

            for (int y = size - 1; y >= 0; --y)
            {
                for (int z = size - 1; z >= 0; --z)
                {
                    if (digits[z] & 1)
                    {
                        continue;
                    }

                    if (x == y || y == z || z == x)
                    {
                        continue;
                    }

                    int num = digits[x] * 100 + digits[y] * 10 + digits[z];

                    visited[num] = true;
                }
            }
        }

        for (int i = 998; i > 0; i -= 2)
        {
            count += visited[i];
        }

        return count;
    }
};
