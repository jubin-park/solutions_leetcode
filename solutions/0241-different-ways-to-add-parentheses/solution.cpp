class Solution {
public:
    vector<int> diffWaysToCompute(string expression) {
        return solveRecursive(expression.c_str(), expression.length());
    }

    vector<int> solveRecursive(const char* expr, size_t len) {
        vector<int> results;

        for (size_t i = 0; i < len; ++i)
        {
            if (expr[i] == '+' || expr[i] == '-' || expr[i] == '*')
            {
                vector<int> lefts = solveRecursive(expr, i);
                vector<int> rights = solveRecursive(&expr[i + 1], len - 1 - i);

                for (int left : lefts)
                {
                    for (int right : rights)
                    {
                        if (expr[i] == '+')
                        {
                            results.push_back(left + right);
                        }
                        else if (expr[i] == '-')
                        {
                            results.push_back(left - right);
                        }
                        else
                        {
                            results.push_back(left * right);
                        }
                    }
                }
            }
        }

        if (results.size() == 0)
        {
            int num = 0;
            for (size_t i = 0; i < len; ++i)
            {
                num *= 10;
                num += expr[i] - '0';
            }
            results.push_back(num);
        }

        return results;
    }
};

