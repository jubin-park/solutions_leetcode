void reverseString(char* s, int sSize)
{
    char* q = s + sSize - 1;
    while (s < q)
    {
        char temp = *s;
        *s = *q;
        *q = temp;
        ++s;
        --q;
    }
}
