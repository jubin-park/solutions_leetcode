

char* toLowerCase(char* s)
{
    char* p = s;
    
    while (*p != '\0')
    {
        if (*p >= 'A' && *p <= 'Z')
        {
            *p |= 0x20;
        }
        ++p;
    }
    
    return s;
}
