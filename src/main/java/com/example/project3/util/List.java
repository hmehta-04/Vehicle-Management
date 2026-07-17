package com.example.project3.util;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Generic list implementation
 * Handles adding, removing, searching, and iteration
 * @author Vaishvi Patel, Himani Mehta
 * @param <E> represents the element that list will hold
 */
public class List<E> implements Iterable<E> {
    private E[] objects;
    private int size;

    /** Initial capacity of the list */
    private static final int CAPACITY = 4;
    /** Represents an element not found in the list */
    private static final int NOT_FOUND = -1;

    /**
     * Creates empty list with an initial capacity defined by CAPACITY
     */
    public List() {
        objects = (E[]) new Object[CAPACITY];
    }

    /**
     * Searches for element and returns its index if found
     * @param e element to search for
     * @return index of the element if found, otherwise NOT_FOUND
     */
    private int find(E e) {
        for(int i = 0; i < size; i++) {
            if(objects[i].equals(e))
                return i;
        }
        return NOT_FOUND;
    }

    /**
     * Expands internal array when capacity is reached
     * The new capacity is size+CAPACITY (increase by 4)
     */
    private void grow() {
        E[] newObjects = (E[]) new Object[size+CAPACITY];
        for(int i = 0; i < size; i++) {
            newObjects[i] = objects[i];
        }
        objects = newObjects;
    }

    /**
     * Checks if list contains specified element
     * @param e element to check
     * @return true if element is present, otherwise false
     */
    public boolean contains(E e) {
        for(int i = 0; i < size; i++) {
            if(objects[i].equals(e))
                return true;
        }
        return false;
    }

    /**
     * Adds element to end of list, expanding capacity of array if needed
     * @param e element to add
     */
    public void add(E e) {
        if(size == objects.length) {
            grow();
        }
        objects[size++] = e;
    }

    /**
     * Removes first occurrence of specified element from list
     * If element is not found, list remains unchanged
     * @param e element to remove
     */
    public void remove(E e) {
        E[]  newObjects = (E[]) new Object[size];
        int index = find(e);
        if(index != NOT_FOUND) {
            for(int i = 0; i < index; i++) {
                newObjects[i] = objects[i];
            }
            for(int i = index+1; i < size; i++){
                newObjects[i-1] = objects[i];
            }
        }
        objects = newObjects;
        size--;
    }

    /**
     * Checks if list is empty
     * @return true if list has no elements, otherwise false
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns current number of elements in list
     * @return size of the list
     */
    public int size() {
        return size;
    }

    /**
     * Returns iterator over elements in list in proper sequence
     * @return Iterator for this list
     */
    public Iterator<E> iterator() {
        return new ListIterator();
    }

    /**
     * Gives element at specified index
     * @param index position of element to retrieve
     * @return element at specified index, null if out of bounds
     */
    public E get(int index) {
        for(int i = 0; i < size; i++) {
            if(index == i) {
                return objects[i];
            }
        }
        return null;
    }

    /**
     * Replaces element at the specified index with new value
     * @param index index of element to replace
     * @param e new element
     */
    public void set(int index, E e) {
        for(int i = 0; i < size; i++) {
            if(index == i) {
                objects[i] = e;
                break;
            }
        }
    }

    /**
     * Returns index of specified element, NOT_FOUND if not in list
     * @param e element to search for
     * @return index of the element, NOT_FOUND if not found
     */
    public int indexOf(E e) {
        for(int i = 0; i < size; i++) {
            if(objects[i].equals(e))
                return i;
        }
        return NOT_FOUND;
    }

    /**
     * Iterator over the elements in List
     */
    private class ListIterator implements Iterator<E> {
        int current = 0;

        /**
         * Returns true if there are more elements to iterate over
         * @return true if another element exists, false otherwise
         */
        public boolean hasNext() {
            return current < size;
        }

        /**
         * Returns next element in iteration
         * @return next element in the list
         * @throws NoSuchElementException if there are no more elements
         */
        public E next() {
            if(!hasNext())
                throw new NoSuchElementException("No more elements");
            return objects[current++];
        }
    }
}
