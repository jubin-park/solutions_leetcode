/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */

#include <algorithm>

class Solution {
public:    
    int maxDepth(TreeNode* root) {
        getMaxDepth(root, 1);
        
        return mMaxDepth;
    }
    
private:
    void getMaxDepth(TreeNode* root, int depth) {
        if (root == nullptr)
        {
            mMaxDepth = 0;
            return;
        }
        
        if (root->left == nullptr && root->right == nullptr)
        {
            mMaxDepth = std::max(mMaxDepth, depth);
            return;
        }
        
        if (root->left != nullptr)
        {
            getMaxDepth(root->left, depth + 1);
        }
        if (root->right != nullptr)
        {
            getMaxDepth(root->right, depth + 1);
        }
    }   
    
    int mMaxDepth;
};
