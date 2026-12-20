package org.example;

public class RequestQueue {
    private final int[] requests;
    private int head;      // индекс головы (откуда удаляем)
    private int tail;      // индекс хвоста (куда добавляем)
    private int size;      // текущее количество элементов
    private final int capacity;

    public RequestQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Ёмкость должна быть положительной");
        }
        this.capacity = capacity;
        this.requests = new int[capacity];
        this.head = 0;
        this.tail = 0;
        this.size = 0;
    }

    // Добавление заявки в хвост очереди
    public void enqueue(int request) {
        if (isFull()) {
            throw new IllegalStateException("Очередь переполнена");
        }
        requests[tail] = request;
        tail = (tail + 1) % capacity;
        size++;
    }

    // Удаление заявки из головы очереди
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        int request = requests[head];
        head = (head + 1) % capacity;
        size--;
        return request;
    }

    // Просмотр головы без удаления
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return requests[head];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
}