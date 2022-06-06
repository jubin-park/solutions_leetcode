

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* plusOne(int* digits, int digitsSize, int* returnSize)
{
    bool is_decimal = true;
    for (int i = 0; i < digitsSize; ++i)
    {
        if (digits[i] != 9)
        {
            is_decimal = false;
            break;
        }
    }
    
    if (is_decimal)
    {
        const int newSize = digitsSize + 1;
        int* new_digits = NULL;
        new_digits = (int*)calloc(newSize, sizeof(int));
        *new_digits = 1;
        
        *returnSize = newSize;
        
        return new_digits;
    }
    else
    {
        int* new_digits = NULL;
        new_digits = (int*)malloc(digitsSize * sizeof(int));
        
        for (int i = 0; i < digitsSize; ++i)
        {
            new_digits[i] = digits[i];
        }
        
        new_digits[digitsSize - 1]++;
        for (int i = digitsSize - 1; i > 0; --i)
        {
            new_digits[i - 1] += new_digits[i] / 10;
            new_digits[i] %= 10;
        }
        
        *returnSize = digitsSize;
        
        return new_digits;
    }
}
