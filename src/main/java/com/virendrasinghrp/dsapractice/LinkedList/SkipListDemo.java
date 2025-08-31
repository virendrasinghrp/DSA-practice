package com.virendrasinghrp.dsapractice.LinkedList;

import java.util.Random;

public class SkipListDemo {
    public static void main(String[] args) {
        /**
         * Code taken from [https://github.com/doocs/leetcode/blob/main/solution/1200-1299/1206.Design%20Skiplist/README_EN.md]
         * For explaination check [https://workik.com/ai-code-explainer]
         *
         * Your Skiplist object will be instantiated and called as such:
         * Skiplist obj = new Skiplist();
         * boolean param_1 = obj.search(target);
         * obj.add(num);
         * boolean param_3 = obj.erase(num);
         */

        SkipList list = new SkipList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list.search(1);
        list.search(8);
    }
}

class SkipList {
    private static final int MAX_LEVEL = 32;
    private static final double P = 0.25;
    private static final Random RANDOM = new Random();
    private final Node head = new Node(-1, MAX_LEVEL);
    private int level = 0;

    public SkipList() {
    }

    public boolean search(int target) {
        Node curr = head;
        for (int i = level - 1; i >= 0; --i) {
            curr = findClosest(curr, i, target);
            if (curr.next[i] != null && curr.next[i].val == target) {
                System.out.println("Found searched value: true");
                return true;
            }
        }
        System.out.println("Found searched value: false");
        return false;
    }

    public void add(int num) {
        Node curr = head;
        int lv = randomLevel();
        Node node = new Node(num, lv);
        level = Math.max(level, lv);
        for (int i = level - 1; i >= 0; --i) {
            curr = findClosest(curr, i, num);
            if (i < lv) {
                node.next[i] = curr.next[i];
                curr.next[i] = node;
            }
        }
    }

    public boolean erase(int num) {
        Node curr = head;
        boolean ok = false;
        for (int i = level - 1; i >= 0; --i) {
            curr = findClosest(curr, i, num);
            if (curr.next[i] != null && curr.next[i].val == num) {
                curr.next[i] = curr.next[i].next[i];
                ok = true;
            }
        }
        while (level > 1 && head.next[level - 1] == null) {
            --level;
        }
        return ok;
    }

    private Node findClosest(Node curr, int level, int target) {
        while (curr.next[level] != null && curr.next[level].val < target) {
            curr = curr.next[level];
        }
        return curr;
    }

    private static int randomLevel() {
        int level = 1;
        while (level < MAX_LEVEL && RANDOM.nextDouble() < P) {
            ++level;
        }
        return level;
    }

    static class Node {
        int val;
        Node[] next;

        Node(int val, int level) {
            this.val = val;
            next = new Node[level];
        }
    }
}

/**
 * Your Skiplist object will be instantiated and called as such:
 * Skiplist obj = new Skiplist();
 * boolean param_1 = obj.search(target);
 * obj.add(num);
 * boolean param_3 = obj.erase(num);
 */


///////////////////////////////////////////////////////////////////////

// AI simplified solution, giving error.

//package com.virendrasinghrp.dsapractice.LinkedList;
//
//        import java.util.Random;
//
//public class SkipListDemo {
//    public static void main(String[] args) {
//        /**
//         * Code taken from [https://github.com/doocs/leetcode/blob/main/solution/1200-1299/1206.Design%20Skiplist/README_EN.md]
//         * For explaination check [https://workik.com/ai-code-explainer]
//         *
//         * Your Skiplist object will be instantiated and called as such:
//         * Skiplist obj = new Skiplist();
//         * boolean param_1 = obj.search(target);
//         * obj.add(num);
//         * boolean param_3 = obj.erase(num);
//         */
//
//        SkipList list = new SkipList();
//        list.add(1);
//        list.add(2);
//        list.add(3);
//        list.add(4);
//        list.add(5);
//
//        list.search(1);
////        list.search(8);
//    }
//}
//
//class SkipList {
//    private static final int MAX_LEVEL = 32;
//    private static final double P = 0.25;
//    private static final Random RANDOM = new Random();
//    private final Node head = new Node(-1, MAX_LEVEL);
//    private int level = 0;
//
//    public SkipList() {
//    }
//
//    public boolean search(int target) {
//        Node curr = head;
//        for (int i = level; i >= 0; i--) {
//            while (curr.forward[i] != null && curr.forward[i].value < target) {
//                curr = curr.forward[i];
//            }
//        }
//        curr = curr.forward[0];
//        System.out.println("Found searched value: " + (curr != null && curr.value == target));
//        return curr != null && curr.value == target;
//    }
//
//    public void add(int num) {
//        int newLevel = randomLevel();
//        if (newLevel > level) {
//            level = newLevel;
//        }
//        Node newNode = new Node(num, newLevel);
//        Node curr = head;
//        Node[] update = new Node[newLevel + 1];
//
//        for (int i = level; i >= 0; i--) {
//            while (curr.forward[i] != null && curr.forward[i].value < num) {
//                curr = curr.forward[i];
//            }
//            update[i] = curr;
//        }
//
//        for (int i = 0; i <= newLevel; i++) {
//            newNode.forward[i] = update[i].forward[i];
//            update[i].forward[i] = newNode;
//        }
//    }
//
//    public boolean erase(int num) {
//        Node curr = head;
//        Node[] update = new Node[level + 1];
//        boolean found = false;
//
//        for (int i = level; i >= 0; i--) {
//            while (curr.forward[i] != null && curr.forward[i].value < num) {
//                curr = curr.forward[i];
//            }
//            update[i] = curr;
//        }
//        curr = curr.forward[0];
//
//        if (curr != null && curr.value == num) {
//            found = true;
//            for (int i = 0; i <= level; i++) {
//                if (update[i].forward[i] != curr) {
//                    break;
//                }
//                update[i].forward[i] = curr.forward[i];
//            }
//            while (level > 0 && head.forward[level] == null) {
//                level--;
//            }
//        }
//        return found;
//    }
//
//    private static int randomLevel() {
//        int level = 0;
//        while (level < MAX_LEVEL && RANDOM.nextDouble() < P) {
//            level++;
//        }
//        return level;
//    }
//
//    static class Node {
//        int value;
//        Node[] forward;
//
//        public Node(int value, int level) {
//            this.value = value;
//            this.forward = new Node[level + 1];
//        }
//    }
//}
