import edu.princeton.cs.algs4.StdRandom;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class RandomizedQueue<Item> implements Iterable<Item> {

    private Item[] items;
    private static final int DEFAULT_CAPACITY = 10;

    private int size;
    private int capacity;

    // construct an empty randomized queue
    public RandomizedQueue() {
        items = (Item[]) new Object[DEFAULT_CAPACITY];

        size = 0;
        capacity = DEFAULT_CAPACITY;
    }

    // is the randomized queue empty?
    public boolean isEmpty() {
        return size == 0;
    }

    // return the number of items on the randomized queue
    public int size() {
        return size;
    }

    // add the item
    public void enqueue(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("item cant be null");
        }

        if (size == capacity) {
            // 扩容
            enlarge();
        }
        items[size] = item;
        size++;
    }

    // remove and return a random item
    public Item dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("empty queue");
        }

        int chosen = StdRandom.uniformInt(size);
        Item item = items[chosen];
        swap(chosen, size - 1); // 与最后一个元素交换，然后删去，size--，保证[0, size)的元素有效
        size--;
        if (size <= capacity / 4 && capacity >= 2 * DEFAULT_CAPACITY) {
            shrink();
        }
        return item;
    }

    // return a random item (but do not remove it)
    public Item sample() {
        if (isEmpty()) {
            throw new NoSuchElementException("empty queue");
        }

        return items[StdRandom.uniformInt(size)];
    }

    // return an independent iterator over items in random order
    public Iterator<Item> iterator() {
        return new RandomizedQueueIterator();
    }

    private class RandomizedQueueIterator implements Iterator<Item> {

        Item[] myItems;
        int index;
        int mySize;

        public RandomizedQueueIterator() {
            myItems = (Item[]) new Object[size];
            for (int i = 0; i < size; i++) {
                myItems[i] = items[i];
            }
            StdRandom.shuffle(myItems);
            index = 0;
            mySize = size;
        }

        @Override
        public boolean hasNext() {
            return index < mySize;
        }

        @Override
        public Item next() {
            if (!hasNext()) {
                throw new NoSuchElementException("no futher element");
            }
            Item nextItem = myItems[index];
            index++;
            return nextItem;
        }
    }

    private void swap(int idx1, int idx2) {
        Item item = items[idx1];
        items[idx1] = items[idx2];
        items[idx2] = item;
    }

    /**
     * 扩充到2*capacity+1
     * 在size==capacity之后要插入元素时调用
     */
    private void enlarge() {
        int newCapacity = capacity * 2 + 1;
        Item[] newItems = (Item[]) new Object[newCapacity];
        for (int i = 0; i < size; i++) {
            newItems[i] = items[i];
        }
        capacity = newCapacity;
        items = newItems;
    }

    /**
     * 缩小到capacity/2
     * 在size <= capacity / 4之后调用，防抖动
     */
    private void shrink() {
        int newCapacity = capacity / 2;
        Item[] newItems = (Item[]) new Object[newCapacity];
        for (int i = 0; i < size && i < newCapacity; i++) {
            newItems[i] = items[i];
        }
        capacity = newCapacity;
        items = newItems;
    }

    // unit testing (required)
    public static void main(String[] args) {
        // Integer[] test = new Integer[] { 234, 423, 432, 521, 54, 123, 86, 56, 898 };
        // Arrays.sort(test);
        //
        // System.out.println("test(sorted) = " + Arrays.toString(test));
        //
        //
        // RandomizedQueue<Integer> queue = new RandomizedQueue<>();
        //
        // for (int i = 0; i < test.length; i++) {
        //     queue.enqueue(test[i]);
        // }
        //
        // Integer[] res = new Integer[test.length];
        // for (int i = 0; i < test.length; i++) {
        //     res[i] = queue.dequeue();
        // }
        //
        // System.out.println("before sort: res = " + Arrays.toString(res));
        // Arrays.sort(res);
        // System.out.println("after sort: res = " + Arrays.toString(res));
        //
        // assert Arrays.equals(test, res);
    }

}