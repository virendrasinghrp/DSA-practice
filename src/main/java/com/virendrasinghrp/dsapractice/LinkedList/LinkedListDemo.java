package com.virendrasinghrp.dsapractice.LinkedList;

class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println("Head value is: " + list.head.data);

        Integer peekedValue1 = list.peek();// should be 5
        System.out.println("Peeking at: " + peekedValue1);

        Integer dataRemoved = list.remove();
        System.out.println("Removed values is: " + dataRemoved);// should be 5

        Integer peekedValue2 = list.peek();// should be 4
        System.out.println("Peeking at: " + peekedValue2);

        list.traverse(list.head);

        list.size();

        System.out.println("Head value is: " + list.head.data);


    }
}

class LinkedList{
    Node head = null;

    static class Node{
        Integer data = 0;
        Node next = null;

        public Node(Integer data) {
            this.data = data;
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
    }

    public void add(Integer data){
        if(head != null) {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
        } else {
            Node newNode = new Node(data);
            head = newNode;
        }
    }

    public Integer remove(){
        if(head != null) {
            Node nodeToBeDeleted = head;
            head = head.next;
            return nodeToBeDeleted.data;
        }
        return null;
    }

    public Integer peek() {
        return head.data;
    }

    public void traverse(Node head) {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + ", ");
            temp = temp.next;
        }
        System.out.println();//New line at end
    }

    public int size() {
        int count = 0;
        Node temp = head;
        while(temp != null) {
            count++;
            temp = temp.next;
        }
        System.out.println("Size of LinkedList is: " + count);
        return count;
    }
}