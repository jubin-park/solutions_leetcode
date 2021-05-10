

int romanToInt(char * s){
    int decimal = 0;
    
    while ('\0' != *s) {
        switch (*s)
        {
            case 'I':
                if ('V' == s[1]) {
                    decimal += 4;
                    ++s;
                }
                else if ('X' == s[1]) {
                    decimal += 9;
                    ++s;
                }
                else {
                    ++decimal;
                }
                break;
                
            case 'V':
                decimal += 5;
                break;
                
            case 'X':
                if ('L' == s[1]) {
                    decimal += 40;
                    ++s;
                }
                else if ('C' == s[1]) {
                    decimal += 90;
                    ++s;
                }
                else {
                    decimal += 10;
                }
                break;
                
            case 'L':
                decimal += 50;
                break;
                
            case 'C':
                if ('D' == s[1]) {
                    decimal += 400;
                    ++s;
                }
                else if ('M' == s[1]) {
                    decimal += 900;
                    ++s;
                }
                else {
                    decimal += 100;
                }
                break;
                
            case 'D':
                decimal += 500;
                break;
                
            case 'M':
                decimal += 1000;
                break;
        }
        
        ++s;
    }
    
    return decimal;
}
