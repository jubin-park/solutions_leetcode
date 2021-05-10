bool isPalindrome(int x){
    if (x < 0) {
        return false;
    }
    
    char buf[10];
    char* p = buf;
    char* q = buf;
    
    while (x != 0) {
        *q++ = x % 10;
        x /= 10;
    }
    if (buf < q) {
    	--q;
	}

    while (p < q) {
        if (*p++ != *q--) {
            return false;
        }
    }
    
    return true;
}
