int hammingWeight(uint32_t n)
{
    int count = 0;
    while (n != 0U)
    {
        count += n & 1U;
        n >>= 1L;
    }
    return count;
}
