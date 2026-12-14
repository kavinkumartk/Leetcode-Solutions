/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    private ListNode findingKthNode(ListNode temp,int k)
    {
        k-=1;
        while(temp!=null&&k>0)
        {
            k--;
            temp=temp.next;
        }
        return temp;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp=head;
        ListNode nextnode=null,prevnode=null;
        while(temp!=null)
        {
            ListNode Kthnode=findingKthNode(temp,k);
            if(Kthnode==null)
            {
                prevnode.next=temp;
                break;
            }
            nextnode=Kthnode.next;
            Kthnode.next=null;
            reverse(temp);
            if(temp==head)
            {
                head=Kthnode;
            }
            else
            {
                prevnode.next=Kthnode;
            }
            prevnode=temp;
            temp=nextnode;
        }
        return head;
    }
    private ListNode reverse(ListNode temp)
    {
        ListNode temp1=temp;
        ListNode prev=null;
        while(temp1!=null)
        {
            ListNode front=temp1.next;
            temp1.next=prev;
            prev=temp1;
            temp1=front;
        }
        return prev;
    }
}