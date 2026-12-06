import java.util.Iterator;
import java.util.NoSuchElementException;

public class Deque<Item> implements Iterable<Item> {

    // 所有的操作最坏情况都必须是O(1)
    // 不能使用数组，因为扩容需要O(n)

    // 节点
    private class DequeNode {
        public DequeNode next;
        public DequeNode prev;
        public Item item;

        public DequeNode(Item item, DequeNode prev, DequeNode next) {
            this.item = item;
            this.prev = prev;
            this.next = next;
        }
    }

    private DequeNode head;
    private int size;

    // construct an empty deque
    public Deque() {
        head = null;
        size = 0;
    }

    // is the deque empty?
    public boolean isEmpty() {
        return size == 0;
    }

    // return the number of items on the deque
    public int size() {
        return size;
    }

    // add the item to the front
    public void addFirst(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("item cant be null");
        }

        DequeNode newNode = new DequeNode(item, null, null);
        if (head == null) {
            // 空链表
            newNode.prev = newNode;
            newNode.next = newNode;
            head = newNode;
        }
        else {
            // 链表非空
            DequeNode tail = head.prev;
            newNode.prev = tail;
            newNode.next = head;
            head.prev = newNode;
            tail.next = newNode;
            head = newNode;
        }

        size++;
    }

    // add the item to the back
    public void addLast(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("item cant be null");
        }

        DequeNode newNode = new DequeNode(item, null, null);
        if (head == null) {
            // 空链表
            newNode.prev = newNode;
            newNode.next = newNode;
            head = newNode;
        }
        else {
            // 链表非空
            DequeNode tail = head.prev;
            newNode.prev = tail;
            newNode.next = head;
            head.prev = newNode;
            tail.next = newNode;
            // 与加到头部的唯一区别就是不改head
        }

        size++;
    }

    // remove and return the item from the front
    public Item removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("empty list");
        }

        Item pop = head.item;

        if (size == 1) {
            // 只有一个元素，头节点设为空
            head = null;
        }
        else {
            head.prev.next = head.next;
            head.next.prev = head.prev;
            head = head.next;
        }

        size--;
        return pop;
    }

    // remove and return the item from the back
    public Item removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("empty list");
        }

        Item pop;

        if (size == 1) {
            pop = head.item;
            head = null;
        }
        else {
            DequeNode tail = head.prev;
            pop = tail.item;
            tail.next.prev = tail.prev;
            tail.prev.next = tail.next;
        }

        size--;
        return pop;
    }

    // return an iterator over items in order from front to back
    public Iterator<Item> iterator() {
        return new DequeIterator();
    }

    private class DequeIterator implements Iterator<Item> {

        private DequeNode curr = head;
        private int remaining = size;

        public boolean hasNext() {
            return remaining > 0; // 包含了头为空的情况(size == 0)
        }

        public Item next() {
            if (!hasNext()) {
                throw new NoSuchElementException("no futher item");
            }
            Item item = curr.item;
            curr = curr.next;
            remaining--;
            return item;
        }
    }

    // private Item[] toArray() {
    //     Item[] res = (Item[]) new Object[size];
    //     if (!isEmpty()) {
    //         int idx = 0;
    //         for (Item i : this) {
    //             res[idx] = i;
    //             idx++;
    //         }
    //     }
    //     return res;
    // }

    // unit testing (required)
    public static void main(String[] args) {
        // Deque<Integer> deque = new Deque<>();
        // deque.addFirst(1);
        // deque.addFirst(2);
        // deque.addFirst(3); // [3, 2, 1]
        // deque.addLast(4);
        // deque.addLast(5);
        // deque.addLast(6); // [3, 2, 1, 4, 5, 6]
        // System.out.println(Arrays.toString(deque.toArray()));
        // assert Arrays.equals(new Integer[] { 3, 2, 1, 4, 5, 6 }, deque.toArray());
        // deque.removeFirst(); // [2, 1, 4, 5, 6]
        // deque.removeLast(); // [2, 1, 4, 5]
        // System.out.println(Arrays.toString(deque.toArray()));
        // assert Arrays.equals(new Integer[] { 2, 1, 4, 5 }, deque.toArray());
    }
}
