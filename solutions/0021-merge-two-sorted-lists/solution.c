#include <assert.h>
#include <malloc.h>

/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */

struct ListNode* createNode()
{
    struct ListNode* new_node = NULL;
    new_node = (struct ListNode*)malloc(sizeof(struct ListNode));
    assert(NULL != new_node);
    
    return new_node;
}

struct ListNode* mergeTwoLists(struct ListNode* list1, struct ListNode* list2)
{
    struct ListNode merged = { 0, NULL };
    struct ListNode* cur = &merged;
    
    while (list1 != NULL && list2 != NULL)
    {
        struct ListNode* new_node = createNode();
        
        if (list1->val < list2->val)
        {
            new_node->val = list1->val;
            list1 = list1->next;
        }
        else
        {
            new_node->val = list2->val;
            list2 = list2->next;
        }
        new_node->next = NULL;
        
        cur->next = new_node;
        cur = cur->next;
    }
    
    while (list1 != NULL)
    {
        struct ListNode* new_node = createNode();
        new_node->val = list1->val;
        new_node->next = NULL;
        
        cur->next = new_node;
        cur = cur->next;
        
        list1 = list1->next;
    }
    
    while (list2 != NULL)
    {
        struct ListNode* new_node = createNode();
        new_node->val = list2->val;
        new_node->next = NULL;
        
        cur->next = new_node;
        cur = cur->next;
        
        list2 = list2->next;
    }
    
    return merged.next;
}
