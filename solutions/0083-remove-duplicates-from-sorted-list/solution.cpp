/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    ListNode* deleteDuplicates(ListNode* head)
    {
        if (head == nullptr)
        {
            return head;
        }
        
        ListNode* cur = head;
        int value = cur->val;
        
        while (cur->next != nullptr)
        {
            if (cur->next->val == value)
            {
                ListNode* del = cur->next;
                cur->next = del->next;
                delete del;
            }
            else
            {
                value = cur->next->val;
                cur = cur->next;
            }
        }
        
        return head;
    }
};
