

bool isPalindrome(char* s)
{
    char palindrome[200001];
    char* q = palindrome;
    
    while (*s != '\0')
    {
        if (*s >= 'A' && *s <= 'Z')
        {
            *q++ = *s ^ 0x20;
        }
        else if (*s >= 'a' && *s <= 'z' || *s >= '0' && *s <= '9')
        {
            *q++ = *s;
        }
        ++s;
    }
    *q-- = '\0';
    
    char* p = palindrome;
    while (p < q)
    {
        if (*p++ != *q--)
        {
            return false;
        }
    }
    
    return true;
}
