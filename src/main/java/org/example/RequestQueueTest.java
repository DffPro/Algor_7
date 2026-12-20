package org.example;

public class RequestQueueTest {

    public static void main(String[] args) {
        testEmptyQueue();
        testFullQueue();
        testFIFO();
        testCircularWrap();
        testSizeMethods();
        System.out.println("Все тесты пройдены!");
    }

    private static void testEmptyQueue() {
        RequestQueue queue = new RequestQueue(3);
        assert queue.isEmpty() : "Очередь должна быть пуста";
        assert queue.size() == 0 : "Размер должен быть 0";

        try {
            queue.dequeue();
            throw new AssertionError("Должно быть исключение для пустой очереди");
        } catch (IllegalStateException e) {
            // ожидаемое поведение
        }

        try {
            queue.peek();
            throw new AssertionError("Должно быть исключение для пустой очереди");
        } catch (IllegalStateException e) {
            // ожидаемое поведение
        }

        System.out.println("✓ Тест пустой очереди пройден");
    }

    private static void testFullQueue() {
        RequestQueue queue = new RequestQueue(2);
        queue.enqueue(1);
        queue.enqueue(2);

        assert queue.isFull() : "Очередь должна быть полна";
        assert queue.size() == 2 : "Размер должен быть 2";

        try {
            queue.enqueue(3);
            throw new AssertionError("Должно быть исключение для полной очереди");
        } catch (IllegalStateException e) {
            // ожидаемое поведение
        }

        System.out.println("✓ Тест полной очереди пройден");
    }

    private static void testFIFO() {
        RequestQueue queue = new RequestQueue(5);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        assert queue.peek() == 10 : "Первый элемент должен быть 10";
        assert queue.dequeue() == 10 : "Деqueue должен вернуть 10";
        assert queue.dequeue() == 20 : "Деqueue должен вернуть 20";
        assert queue.dequeue() == 30 : "Деqueue должен вернуть 30";
        assert queue.isEmpty() : "Очередь должна быть пуста";

        System.out.println("✓ Тест FIFO пройден");
    }

    private static void testCircularWrap() {
        RequestQueue queue = new RequestQueue(3);

        // Заполняем очередь
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);

        // Удаляем два элемента
        assert queue.dequeue() == 1;
        assert queue.dequeue() == 2;

        // Добавляем ещё два — они должны "обернуться" через конец массива
        queue.enqueue(4);
        queue.enqueue(5);

        // Проверяем порядок
        assert queue.dequeue() == 3;
        assert queue.dequeue() == 4;
        assert queue.dequeue() == 5;
        assert queue.isEmpty();

        System.out.println("✓ Тест циклического перехода пройден");
    }

    private static void testSizeMethods() {
        RequestQueue queue = new RequestQueue(4);

        assert queue.size() == 0;
        assert !queue.isFull();
        assert queue.isEmpty();

        queue.enqueue(100);
        assert queue.size() == 1;
        assert !queue.isFull();
        assert !queue.isEmpty();

        queue.enqueue(200);
        queue.enqueue(300);
        queue.enqueue(400);
        assert queue.size() == 4;
        assert queue.isFull();
        assert !queue.isEmpty();

        queue.dequeue();
        assert queue.size() == 3;
        assert !queue.isFull();

        System.out.println("✓ Тест методов size/isEmpty/isFull пройден");
    }
}