

int singleNumber(int* nums, int numsSize)
{
    bool flags[60001] = { false, };
    
    for (int i = 0; i < numsSize; ++i)
    {
        int index = nums[i] + 30000;
        flags[index] = !flags[index];
    }
    
    for (int i = 0; i < numsSize; ++i)
    {
        int index = nums[i] + 30000;
        if (flags[index])
        {
            return index - 30000;
        }
    }
    
    return -1;
}
