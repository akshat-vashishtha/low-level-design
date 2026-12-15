package org.learning.designpatterns.structural;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class BridgeDemo {

    public static void main(String[] args) {
        Lifo array = new ArrayLifo();
        Lifo linkedList = new LinkedListLifo();

        Stack basicStack = new BasicStack(array);
        Stack boundedStack = new BoundedStack(linkedList, 3);

        basicStack.add(10);
        basicStack.add(20);
        System.out.println(basicStack.remove());

        boundedStack.add(100);
        boundedStack.add(200);
        boundedStack.add(300);
        boundedStack.add(400);

        System.out.println(boundedStack.remove());
    }

}

interface Lifo {
    void push(int value);
    int pop();
}

// Implementations
class ArrayLifo implements Lifo {

    private List<Integer> list = new ArrayList<>();

    @Override
    public void push(int value) {
        list.add(value);
        System.out.println("Pushed into Array: " + value);
    }

    @Override
    public int pop() {
        return list.remove(list.size() - 1);
    }
}

class LinkedListLifo implements Lifo {

    private List<Integer> list = new LinkedList<>();

    @Override
    public void push(int value) {
        list.addLast(value);
        System.out.println("Pushed into LinkedList: " + value);
    }

    @Override
    public int pop() {
        return list.removeLast();
    }
}

interface Stack {
    void add(int value);
    int remove();
    void display();
}

class BasicStack implements Stack {

    private Lifo lifo;
    private int size;

    public BasicStack(Lifo lifo) {
        this.lifo = lifo;
    }

    @Override
    public void add(int value) {
        lifo.push(value);
        size++;
    }

    @Override
    public int remove() {
        size--;
        return lifo.pop();
    }

    @Override
    public void display() {
        System.out.println(size);
    }
}

class BoundedStack implements Stack {

    private final Lifo lifo;
    private final int capacity;
    private int size;

    public BoundedStack(Lifo lifo, int capacity) {
        this.lifo = lifo;
        this.capacity = capacity;
    }

    @Override
    public void add(int value) {
        if (size == capacity) {
            System.out.println("Stack is full!");
            return;
        }

        lifo.push(value);
        size++;
    }

    @Override
    public int remove() {
        if (size == 0) {
            System.out.println("Stack is empty!");
            return -1;
        }

        size--;
        return lifo.pop();
    }

    @Override
    public void display() {
        System.out.println(size);
    }
}