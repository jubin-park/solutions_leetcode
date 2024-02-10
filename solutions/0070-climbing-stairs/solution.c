int climbStairs(int n)
{
    static int cacheStairs[46] = { 0, 1, 2 };

    if (n <= 2)
        return cacheStairs[n];

    if (cacheStairs[n] == 0)
        cacheStairs[n] = climbStairs(n - 1) + climbStairs(n - 2);

    return cacheStairs[n];
}
