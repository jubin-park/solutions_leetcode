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
    void reorderList(ListNode* head)
    {
        connectRecursive(&head, head);
    }

    void connectRecursive(ListNode** ppTarget, ListNode* pCurrentOrNull)
    {
        if (pCurrentOrNull == nullptr)
        {
            return;
        }
        connectRecursive(ppTarget, pCurrentOrNull->next);

        ListNode* pOldNextOrNull = (*ppTarget)->next;
        if (pOldNextOrNull != nullptr)
        {
            if (pCurrentOrNull == pOldNextOrNull) // if N is even
            {
                pCurrentOrNull->next = nullptr;
            }
            else
            {
                (*ppTarget)->next = pCurrentOrNull;
                pCurrentOrNull->next = pOldNextOrNull;
                if (pOldNextOrNull->next == pCurrentOrNull) // if N is odd, and occur in loop 
                {
                    pOldNextOrNull->next = nullptr;
                }
            }
            (*ppTarget) = pOldNextOrNull;
        }
    }
};
