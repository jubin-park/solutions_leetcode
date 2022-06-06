#include <malloc.h>

char* longestCommonPrefix(char** strs, int strsSize)
{
    int chrIndex = (-1);
    
    while (1)
    {
        const char c = strs[0][chrIndex + 1];
        if (c == '\0')
        {
            goto exit;
        }
        
        for (int i = 1; i < strsSize; ++i)
        {
            if (strs[i][chrIndex + 1] != c || strs[i][chrIndex + 1] == '\0')
            {
                goto exit;
            }
        }
        
        chrIndex++;
    }
    
exit:
    
    if (chrIndex < 0)
    {
        return "";
    }

    char* pa_prefix = (char*)malloc(chrIndex + 2);
    int i;
    for (i = 0; i <= chrIndex; ++i)
    {
        pa_prefix[i] = strs[0][i];
    }
    pa_prefix[i] = '\0';

    return pa_prefix;
}
