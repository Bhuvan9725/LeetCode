# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def rotateRight(self, head: ListNode | None, k: int) -> ListNode | None:
        temp=head
        n=0
        if head==None:
            return head
        while temp:
            temp=temp.next
            n+=1
        k=k%n
        if k==0:
            return head
        slow=fast=head
        for i in range(k):
            fast=fast.next
        while fast.next:
            slow=slow.next
            fast=fast.next
        head2=slow.next
        slow.next=None
        fast.next=head
        return head2
        
        