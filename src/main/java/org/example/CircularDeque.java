package org.example;

public class CircularDeque {
    private static final int CAPACITY = 1000;

    private final int[] data;
    private int head;   // индекс первого элемента
    private int size;   // текущее количество элементов

    public CircularDeque() {
        data = new int[CAPACITY];
        head = 0;
        size = 0;
    }

    public void addFirst(int value) {
        if (isFull()) throw new IllegalStateException();
        head = (head - 1 + CAPACITY) % CAPACITY;
        data[head] = value;
        size++;
    }

    public void addLast(int value) {
        if (isFull()) throw new IllegalStateException();
        int tail = (head + size) % CAPACITY;
        data[tail] = value;
        size++;
    }

    public int removeFirst() {
        if (isEmpty()) throw new IllegalStateException();
        int value = data[head];
        head = (head + 1) % CAPACITY;
        size--;
        return value;
    }

    public int removeLast() {
        if (isEmpty()) throw new IllegalStateException();
        int tail = (head + size - 1 + CAPACITY) % CAPACITY;
        int value = data[tail];
        size--;
        return value;
    }

    public int first() {
        if (isEmpty()) throw new IllegalStateException();
        return data[head];
    }

    public int last() {
        if (isEmpty()) throw new IllegalStateException();
        int tail = (head + size - 1 + CAPACITY) % CAPACITY;
        return data[tail];
    }

    public int size() { return size; }

    public boolean isEmpty() { return size == 0; }

    public boolean isFull() { return size == CAPACITY; }
}
