class Solution {
public:
    string convertToTitle(int columnNumber)
    {
        string title;
        --columnNumber;
                
        while (columnNumber > 0)
        {
            title += columnNumber % 26 + 'A';
            columnNumber /= 26;
            columnNumber--;
        }
        
        if (columnNumber == 0)
        {
            title += 'A';
        }
        
        for (int i = 0, j = title.length() - 1; i < j; ++i, --j)
        {
            title[i] ^= title[j];
            title[j] ^= title[i];
            title[i] ^= title[j];
        }
        
        return title;
    }
};
