int reverse(char* s)
{
    char* q = s;
    
    while (*q != '\0')
    {
        ++q;
    }
    
    const int len = q - s;
    
    --q;
    while (s < q)
    {
        *s ^= *q;
        *q ^= *s;
        *s ^= *q;
        ++s;
        --q;
    }
    
    return len;
}

char* addBinary(char* a, char* b)
{
    int lenA = reverse(a);
    int lenB = reverse(b);
    int outLen = (lenA > lenB ? lenA : lenB) + 1;
    
    char* out = NULL;
    out = (char*)calloc(outLen + 1, sizeof(char));
    
    for (int i = 0; i < lenA; ++i)
    {
        out[i] = a[i] - '0';
    }
    for (int i = 0; i < lenB; ++i)
    {
        out[i] += b[i] - '0';
    }
    
    for (int i = 0; i < outLen; ++i)
    {
        if (out[i] >= 2)
        {
            out[i + 1] += out[i] >> 1;
            out[i] &= 1;
        }
        out[i] += '0';
    }
    
    if (out[outLen - 1] == '0')
    {
        out[outLen - 1] = '\0';
    }
    
    reverse(out);
    
    return out;
}
