/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */


struct ListNode* addTwoNumbers(struct ListNode* l1, struct ListNode* l2) {
    
    struct ListNode result_root;
    result_root.next = NULL;
    
    struct ListNode* l3 = &result_root;
        
    while (NULL != l1 && NULL != l2) {
        const int sum = l1->val + l2->val;
        
        if (NULL == l3->next) {
            l3->next = malloc(sizeof(struct ListNode));
            l3->next->val = sum % 10;
            l3->next->next = NULL;
            
            if (sum >= 10) {
                l3->next->next = malloc(sizeof(struct ListNode));
                l3->next->next->val = sum / 10;
                l3->next->next->next = NULL;
            }
        }
        else {
            l3->next->val += sum;
            if (l3->next->val >= 10) {
                l3->next->next = malloc(sizeof(struct ListNode));
                l3->next->next->val = l3->next->val / 10;
                l3->next->next->next = NULL;
                
                l3->next->val %= 10;
            }
        }
        
        l1 = l1->next;
        l2 = l2->next;
        l3 = l3->next;
    }
    
    while (NULL != l1) {
        
        if (NULL == l3->next) {
            l3->next = malloc(sizeof(struct ListNode));
            l3->next->val = l1->val;
            l3->next->next = NULL;
        }
        else {
            l3->next->val += l1->val;
            if (l3->next->val >= 10) {
                l3->next->next = malloc(sizeof(struct ListNode));
                l3->next->next->val = l3->next->val / 10;
                l3->next->next->next = NULL;
                
                l3->next->val %= 10;
            }
        }
        
        l1 = l1->next;
        l3 = l3->next;
    }
    
    while (NULL != l2) {
        
        if (NULL == l3->next) {
            l3->next = malloc(sizeof(struct ListNode));
            l3->next->val = l2->val;
            l3->next->next = NULL;
        }
        else {
            l3->next->val += l2->val;
            if (l3->next->val >= 10) {
                l3->next->next = malloc(sizeof(struct ListNode));
                l3->next->next->val = l3->next->val / 10;
                l3->next->next->next = NULL;
                
                l3->next->val %= 10;
            }
        }
        
        l2 = l2->next;
        l3 = l3->next;
    }
    
    return result_root.next;
}
