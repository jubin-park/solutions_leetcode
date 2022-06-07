

int countSegments(char* s)
{
    int count = 0;
    char c = ' ';
    
    while (*s != '\0')
    {
        if (c == ' ' && *s != ' ')
        {
            ++count;
        }
        c = *s;
        ++s;
    }
    
    return count;
}
