

int strStr(char* haystack, char* needle)
{
    char* p = haystack;
    char* q = needle;
    int i = 0;
    
    while (*p != '\0' && *q != '\0')
    {
        if (*p == *q)
        {
            ++q;
        }
        else
        {
            p = p - (q - needle);
            q = needle;
        }
        ++p;
    }
    
    if (*q == '\0')
    {
        return (p - haystack) - (q - needle);
    }
    else
    {
        return -1;
    }
}
