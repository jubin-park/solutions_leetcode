class Solution {
public:
    int lastRemaining(int n)
    {
        return divideRecursive(n, 1, n, false, 1);
    }

    int divideRecursive(int count, int min, int max, bool reversed, int gap)
    {
        if (min == max)
        {
            return min;
        }

        if (count & 1)
        {
            return divideRecursive(count >> 1, min + gap, max - gap, !reversed, gap << 1);
        }   
        else if (!reversed)
        {
            return divideRecursive(count >> 1, min + gap, max, !reversed, gap << 1);
        }
        else
        {
            return divideRecursive(count >> 1, min, max - gap, !reversed, gap << 1);
        }
    }
};
