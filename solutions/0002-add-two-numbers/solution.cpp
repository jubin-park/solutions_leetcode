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
    ListNode* addTwoNumbers(ListNode* l1, ListNode* l2) {
        ListNode resultHead;
        
        addTwoNumbersRecursive(l1, l2, &resultHead.next, 0);

        return resultHead.next;
    }

    void addTwoNumbersRecursive(ListNode* l1, ListNode* l2, ListNode** ppResult, int sum)
    {
        if (l1 != nullptr && l2 != nullptr)
        {
            sum += l1->val + l2->val;
            *ppResult = new ListNode(sum % 10);
            addTwoNumbersRecursive(l1->next, l2->next, &(*ppResult)->next, sum / 10);
        }
        else if (l1 != nullptr)
        {
            sum += l1->val;
            *ppResult = new ListNode(sum % 10);
            addTwoNumbersRecursive(l1->next, nullptr, &(*ppResult)->next, sum / 10);
        }
        else if (l2 != nullptr)
        {
            sum += l2->val;
            *ppResult = new ListNode(sum % 10);
            addTwoNumbersRecursive(nullptr, l2->next, &(*ppResult)->next, sum / 10);
        }
        else if (sum > 0)
        {
            *ppResult = new ListNode(sum);
        }
        else
        {
            // do nothing
        }
    }
};
