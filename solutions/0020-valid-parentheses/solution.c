bool isValid(const char* s)
{
    char stack[10000];
    int top = (-1);
    
    while (*s != '\0')
    {
        switch (*s)
        {
            case '(':
            case '{':
            case '[':
                stack[++top] = *s;
                break;
                
            case ')':                
            case '}':
            case ']':
                if (top < 0)
                {
                    return false;
                }
                else if ((stack[top] == '(' && *s == ')') ||
                         (stack[top] == '{' && *s == '}') ||
                         (stack[top] == '[' && *s == ']'))
                {
                    --top;
                }
                else
                {
                    return false;
                }
                break;
        }
        s++;
    }
    
    return top == (-1);
}
