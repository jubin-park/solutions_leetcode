

int lengthOfLastWord(char* s)
{
    int len = 0;
    char* p = s;
    while (*p != '\0')
    {
        ++p;
    }
    --p;
    
    while (p >= s && *p == ' ')
    {
        --p;
    }
    
    while (p >= s && *p != ' ')
    {
        --p;
        ++len;
    }
    
    return len;
}
