package org.example;

import java.util.Scanner;

public class PrefixCalculator {

    // Собственный стек на массиве
    private static class Stack {
        private int[] data;
        private int top;

        public Stack(int capacity) {
            data = new int[capacity];
            top = -1;
        }

        public void push(int value) {
            data[++top] = value;
        }

        public int pop() {
            return data[top--];
        }

        public int peek() {
            return data[top];
        }

        public boolean isEmpty() {
            return top == -1;
        }

        public int size() {
            return top + 1;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLine()) {
            System.out.println("ERROR");
            return;
        }

        String line = scanner.nextLine().trim();

        if (line.isEmpty()) {
            System.out.println("ERROR");
            return;
        }

        String[] tokens = line.split("\\s+");

        // Стек для вычислений (максимум размер равен количеству токенов)
        Stack stack = new Stack(tokens.length);

        try {
            // Просмотр справа налево
            for (int i = tokens.length - 1; i >= 0; i--) {
                String token = tokens[i];

                if (isOperator(token)) {
                    // Для оператора нужно два операнда
                    if (stack.size() < 2) {
                        System.out.println("ERROR");
                        return;
                    }

                    int operand1 = stack.pop();
                    int operand2 = stack.pop();
                    int result = applyOperator(token, operand1, operand2);

                    if (result == Integer.MIN_VALUE) {
                        // Ошибка деления на ноль
                        System.out.println("ERROR");
                        return;
                    }

                    stack.push(result);
                } else {
                    // Число
                    try {
                        int number = Integer.parseInt(token);
                        stack.push(number);
                    } catch (NumberFormatException e) {
                        System.out.println("ERROR");
                        return;
                    }
                }
            }

            // В стеке должно остаться ровно одно число
            if (stack.size() != 1) {
                System.out.println("ERROR");
                return;
            }

            System.out.println(stack.pop());

        } catch (Exception e) {
            System.out.println("ERROR");
        }
    }

    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") ||
                token.equals("*") || token.equals("/");
    }

    private static int applyOperator(String operator, int operand1, int operand2) {
        switch (operator) {
            case "+":
                return operand1 + operand2;
            case "-":
                return operand1 - operand2;
            case "*":
                return operand1 * operand2;
            case "/":
                if (operand2 == 0) {
                    return Integer.MIN_VALUE; // Сигнал ошибки деления на ноль
                }
                return operand1 / operand2;
            default:
                return Integer.MIN_VALUE;
        }
    }
}