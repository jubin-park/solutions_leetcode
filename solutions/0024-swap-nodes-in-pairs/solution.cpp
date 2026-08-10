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
    ListNode* swapPairs(ListNode* head) {
        ListNode dummy(0, head);

        swapRecursive(&dummy);

        return dummy.next;
    }

    void swapRecursive(ListNode* pHead)
    {
        ListNode* pFirstOrNull = pHead->next;
        if (pFirstOrNull == nullptr)
        {
            return;
        }

        ListNode* pSecondOrNull = pFirstOrNull->next;
        if (pSecondOrNull == nullptr)
        {
            return;
        }

        pFirstOrNull->next = pSecondOrNull->next;
        pSecondOrNull->next = pFirstOrNull;
        pHead->next = pSecondOrNull;

        swapRecursive(pFirstOrNull);
    }
};
