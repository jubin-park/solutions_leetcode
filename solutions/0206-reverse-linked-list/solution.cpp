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
    ListNode* reverseList(ListNode* head) {
        reverseRecursive(&head);
        return head;
    }

    void reverseRecursive(ListNode** ppHead) {
        ListNode* pCurrentOrNull = *ppHead;
        if (pCurrentOrNull == nullptr) {
            return;
        }

        ListNode* pNextOrNull = pCurrentOrNull->next;
        if (pNextOrNull == nullptr) {
            return;
        }
        pCurrentOrNull->next = nullptr;

        *ppHead = pNextOrNull;

        reverseRecursive(ppHead);

        pNextOrNull->next = pCurrentOrNull;
    }
};
