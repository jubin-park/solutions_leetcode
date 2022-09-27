void swap(int* const a, int* const b)
{
    int temp = *a;
    *a = *b;
    *b = temp;
}

void moveZeroes(int* const nums, const int numsSize)
{
    for (int i = 0; i < numsSize; ++i)
    {
        if (nums[i] != 0)
        {
            for (int x = i; x > 0 && nums[x - 1] == 0; --x)
            {
                swap(nums + x - 1, nums + x);
            }
        }
    }
}
