class Solution {
public:
    vector<int> findEvenNumbers(const vector<int>& digits) {
        bool registered[1000] = {false};
        vector<int> evens;
        evens.reserve(500);

        for (int x = digits.size() - 1; x >= 0; --x)
        {
            if (digits[x] == 0) {
                continue;
            }
            
            for (int y = digits.size() - 1; y >= 0; --y)
            {
                for (int z = digits.size() - 1; z >= 0; --z)
                {
                    if (x == y || y == z || z == x)
                    {
                        continue;
                    }

                    if ((digits[z] & 1) == 0)
                    {
                        int num = digits[x] * 100 + digits[y] * 10 + digits[z];
                        registered[num] = true;
                    }
                }
            }
        }

        for (int i = 100; i < 1000; i += 2)
        {
            if (registered[i])
            {
                evens.push_back(i);
            }
        }

        return evens;
    }
};
