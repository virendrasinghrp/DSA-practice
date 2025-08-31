package com.virendrasinghrp.dsapractice.LinkedList;

public class CircularLinkedListDemo {
    public static void main(String[] args) {
        CircularLinkedList circularLinkedList = new CircularLinkedList();
        circularLinkedList.add(1);
        circularLinkedList.add(2);
        circularLinkedList.add(3);
        circularLinkedList.add(4);
        circularLinkedList.add(5);

        circularLinkedList.traverse();

        circularLinkedList.peek();

        circularLinkedList.remove();

        circularLinkedList.peek();

        circularLinkedList.traverse();

        circularLinkedList.size();

    }
}

class CircularLinkedList{
    Node head;

    static class Node {
        Integer data;
        Node next;

        public Node(Integer data) {
            this.data = data;
        }

        public Integer getData() {
            return data;
        }

        public void setData(Integer data) {
            this.data = data;
        }

        public Node getNext() {
            return next;
        }

        public void setNext(Node next) {
            this.next = next;
        }
    }

    public void add(Integer data) {
        Node newNode = new Node(data);
        Node temp = head;
        if(temp == null) {
            head = newNode;
            head.next = head;
            return;
        }
        while(temp.next != head) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.next = head;
        head = newNode;
    }

    public Integer remove() {
        Node toRmeove = head;
        Node temp = head;

        if(temp == null)
            return 0;
        if(temp.next == null) {
            head = null;
            head.next = null;
            System.out.println("Head removed is: " + temp.data
                    + ". New head is: " + "NULL");
            return temp.data;
        } else {
            while (temp.next != head) {
                temp = temp.next;
            }
            temp.next = head.next;
            head = head.next;
            System.out.println("Head removed is: " + toRmeove.data
                    + ". New head is: " + head.data);
            return temp.data;

        }
    }

    public Integer peek() {
        System.out.println("Peeked value is: " + head.data);
        return head.data;
    }

    public void traverse() {
        Node temp = head;
        if(temp == null)
            return;
        while(temp.next != head) {
            System.out.print(temp.data + ", ");
            temp = temp.next;
        }
        System.out.print(temp.data + ", ");
        System.out.println();// New Line
    }

    public Integer size() {
        Node temp = head;
        Integer size = 0;
        if(head == null)
            return size;
        while(temp.next != head) {
            size++;
            temp = temp.next;
        }
        size++;// For last tmep value beofor head
        System.out.println("Size of CircularLinkedList is: " + size);
        return size;
    }

}