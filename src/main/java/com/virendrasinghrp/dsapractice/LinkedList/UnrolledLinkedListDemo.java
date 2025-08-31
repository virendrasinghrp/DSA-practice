package com.virendrasinghrp.dsapractice.LinkedList;

public class UnrolledLinkedListDemo {
    public static void main(String[] args) {
        UnrolledLinkedList list = new UnrolledLinkedList(3);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println("Head value is: " + list.urllHead.blockHead.data);

        list.traverse();

        list.findKthElement(3);
    }
}

class UnrolledLinkedList {
    private final int MAX_ELEMENT_IN_URLLNODE;

    private int totalElements;

    public UnrolledLinkedList(int MAX_ELEMENT_IN_URLLNODE) {
        this.MAX_ELEMENT_IN_URLLNODE = MAX_ELEMENT_IN_URLLNODE;
    }

    URLLNode urllHead = null;

    static class URLLNode {
        int currNoOfElementsInThisNode;
        URLLNode next;

        BlockNode blockHead;

        public URLLNode(int data) {
            BlockNode blockHead = new BlockNode(data);
            this.blockHead = blockHead;
        }

        public int getCurrNoOfElementsInThisNode() {
            return currNoOfElementsInThisNode;
        }

        public void setCurrNoOfElementsInThisNode(int currNoOfElementsInThisNode) {
            this.currNoOfElementsInThisNode = currNoOfElementsInThisNode;
        }

        public URLLNode getNext() {
            return this.next;
        }

        public void setNext(URLLNode next) {
            this.next = next;
        }
    }

    static class BlockNode {
        int data;
        BlockNode next;

        public BlockNode(int data) {
            this.data = data;
        }

        public int getData() {
            return data;
        }

        public void setData(int data) {
            this.data = data;
        }

        public BlockNode getNext() {
            return next;
        }

        public void setNext(BlockNode next) {
            this.next = next;
        }
    }

    public void add(int data) {
        URLLNode tempOuter = urllHead;
        if (tempOuter == null) {
            urllHead = new URLLNode(data); // Assign to urllHead
            urllHead.setCurrNoOfElementsInThisNode(1); // Initialize the count
        } else {
            URLLNode prevNode = null;
            while (tempOuter != null && tempOuter.currNoOfElementsInThisNode >= MAX_ELEMENT_IN_URLLNODE) {
                if(tempOuter.next == null)
                    prevNode = tempOuter;
                tempOuter = tempOuter.next;
            }
            if(tempOuter == null){
                tempOuter = new URLLNode(data);
                prevNode.next = tempOuter;
            } else {
                BlockNode tempInner = tempOuter.blockHead;
                while (tempInner.next != null) {
                    tempInner = tempInner.next;
                }
                tempInner.next = new BlockNode(data);
            }

            tempOuter.currNoOfElementsInThisNode++;
        }
        totalElements++;
    }

    public int remove() {
        URLLNode tempOuter = urllHead;
        if(tempOuter == null) {
            System.out.println("List is empty.");
            return 0;
        }
        while(tempOuter.next != null)
            tempOuter = tempOuter.next;

        BlockNode tempInner = tempOuter.blockHead;
        while(tempInner.next != null && tempInner.next.next != null)
            tempInner = tempInner.next;
        BlockNode toRemove = tempInner.next;
        tempInner.next = null;
        System.out.println("Removed value is: " + toRemove.data);
        tempOuter.currNoOfElementsInThisNode--;
        totalElements--;
        return toRemove.data;
    }

    public void traverse() {
        URLLNode tempOuter = urllHead;
        if(tempOuter == null) {
            System.out.println("List is empty.");
            return;
        }
        System.out.print("Traverse: ");
        while(tempOuter != null) {
            BlockNode tempInner = tempOuter.blockHead;
            while(tempInner != null) {
                System.out.print(tempInner.data);
                System.out.print(", ");
                tempInner = tempInner.next;
            }
            tempOuter = tempOuter.next;
        }
        System.out.println();
    }

    public int size() {
        return totalElements;
    }

    public int findKthElement(int k) {
        URLLNode tempOuter = urllHead;
        int skipUrlNode = k/MAX_ELEMENT_IN_URLLNODE;
        int ithBlockNode = k%MAX_ELEMENT_IN_URLLNODE;
        for(int i = 0 ; i<skipUrlNode ; i++)
            tempOuter = tempOuter.next;

        BlockNode tempInner = tempOuter.blockHead;
        for (int i = 0 ; i<ithBlockNode ; i++)
            tempInner = tempInner.next;
        System.out.println("Kth(" + k + ") element value is: " + tempInner.data);
        return tempInner.data;

    }

}
