int searchInsert(const int* const nums, const int numsSize, const int target)
{
    if (target < nums[0])
    {
        return 0;
    }
    else if (nums[numsSize - 1] < target)
    {
        return numsSize;
    }
    
    int left = 0;
    int right = numsSize - 1;
    
    while (left <= right)
    {
        int mid = left + right >> 1;
        if (nums[mid] == target)
        {
            return mid;
        }
        else if (nums[mid] < target)
        {
            if (target < nums[mid + 1])
            {
                return mid + 1;
            }
            left = mid + 1;
        }
        else // target < nums[mid]
        {
            if (nums[mid - 1] < target)
            {
                return mid;
            }
            right = mid - 1;
        }
    }
    
    return (-1);
}
