class Solution {
public:
    char kthCharacter(int k) {
        int cnt = 0;
        recursive(&k, &cnt, 1);
        return 'a' + (cnt % 26);
    }
    
    void recursive(int* k, int* cnt, int level)
    {
        if (level > *k)
        {
            return;
        }

        recursive(k, cnt, level << 1);

        if (*k > level)
        {
            *k -= level;
            ++*cnt;
        }
    }
};
