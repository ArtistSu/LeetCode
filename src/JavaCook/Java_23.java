package JavaCook;

import java.util.PriorityQueue;

public class Java_23 {
    /**
     * n is the total number of nodes
     * k is each recursive call scans all K linked lists to find the minimum node.
     * @TimeComplexity O(n*log(k))
     * @SpaceComplexity O(k)
     */
    public ListNode mergeKLists_google_l4(ListNode[] lists) {
        PriorityQueue<ListNode> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));

        for (ListNode node : lists) {
            if (node != null) {
                pq.offer(node);
            }
        }

        ListNode dummy = new ListNode();
        ListNode curr = dummy;

        while (!pq.isEmpty()) {
            ListNode node = pq.poll();

            curr.next = node;
            curr = curr.next;

            if (node.next != null) {
                pq.offer(node.next);
            }
        }

        return dummy.next;
    }
}
