

int mySqrt(int x)
{
    int sqrt = 0;
    
    while ((long long)sqrt * sqrt < (long long)x)
    {
        ++sqrt;   
    }
    
    if ((long long)sqrt * sqrt > (long long)x)
    {
        --sqrt;
    }
    
    return sqrt;
}
