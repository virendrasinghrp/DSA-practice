package com.virendrasinghrp.dsapractice.LinkedList;

public class DoublyLinkedListDemo {
    public static void main(String[] args) {
        DoublyLinkedList doublyLinkedList = new DoublyLinkedList();
        doublyLinkedList.add(1);
        doublyLinkedList.add(2);
        doublyLinkedList.add(3);
        doublyLinkedList.add(4);
        doublyLinkedList.add(5);

        doublyLinkedList.traverse();

        doublyLinkedList.peek();

        doublyLinkedList.remove();

        doublyLinkedList.peek();

        doublyLinkedList.traverse();

    }
}

class DoublyLinkedList{
    Node head;

    static class Node {
        Integer data;
        Node next;
        Node prev;

        public Node(Integer data) {
            this.data = data;
            this.prev = null;
            this.next = null;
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

        public Node getPrev() {
            return prev;
        }

        public void setPrev(Node prev) {
            this.prev = prev;
        }
    }

    public void add(Integer data) {
        if(head != null) {
            Node newNode = new Node(data);
            head.prev = newNode;
            newNode.next = head;
            this.head = newNode;
            return;
        }
        Node newNode = new Node(data);
        head = newNode;
        return;
    }

    public Integer remove() {
        Node toRemove = this.head;
        head = head.next;
        head.prev = null;
        toRemove.next = null;
        System.out.println("Head removed is: " + toRemove.data
                + ". New head is: " + head.data);
        return head.data;
    }

    public Integer peek() {
        System.out.println("Peeked value is: " + head.data);
        return head.data;
    }

    public void traverse() {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + ", ");
            temp = temp.next;
        }
        System.out.println();//New line
    }
}
