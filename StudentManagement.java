class Node {

    int studentID;
    String name;
    String course;
    double gpa;
    int height;

    Node left, right;

    Node(int id, String n, String c, double g) {

        studentID = id;
        name = n;
        course = c;
        gpa = g;
        height = 1;
    }
}

class AVLTree {

    int height(Node node) {

        if (node == null)
            return 0;

        return node.height;
    }

    int getBalance(Node node) {

        if (node == null)
            return 0;

        return height(node.left) - height(node.right);
    }

    Node rightRotate(Node y) {

        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {

        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    Node insert(Node node, int id, String name, String course, double gpa) {

        if (node == null)
            return new Node(id, name, course, gpa);

        if (id < node.studentID)
            node.left = insert(node.left, id, name, course, gpa);

        else if (id > node.studentID)
            node.right = insert(node.right, id, name, course, gpa);

        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL Rotation
        if (balance > 1 && id < node.left.studentID)
            return rightRotate(node);

        // RR Rotation
        if (balance < -1 && id > node.right.studentID)
            return leftRotate(node);

        // LR Rotation
        if (balance > 1 && id > node.left.studentID) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL Rotation
        if (balance < -1 && id < node.right.studentID) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Display AVL Tree Structure
    void printTree(Node root, String indent, boolean last) {

        if (root != null) {

            System.out.print(indent);

            if (last) {
                System.out.print("└── ");
                indent += "    ";
            }
            else {
                System.out.print("├── ");
                indent += "│   ";
            }

            System.out.println(root.studentID + " (" + root.name + ")");

            printTree(root.right, indent, false);
            printTree(root.left, indent, true);
        }
    }

    // Inorder Traversal
    void inorder(Node root) {

        if (root != null) {

            inorder(root.left);

            System.out.print(root.studentID + " (" + root.name + ")   ");

            inorder(root.right);
        }
    }
}

public class StudentManagement {

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        Node root = null;

        root = tree.insert(root, 30, "Rahul", "CSE", 8.5);
        root = tree.insert(root, 20, "Sneha", "ECE", 9.1);
        root = tree.insert(root, 40, "Arjun", "IT", 8.0);
        root = tree.insert(root, 10, "Priya", "AI", 9.3);
        root = tree.insert(root, 25, "Kiran", "DS", 8.7);
        root = tree.insert(root, 50, "Meena", "CSE", 8.9);

        System.out.println("? Final AVL Tree Structure:\n");

        tree.printTree(root, "", true);

        System.out.println("\n? Inorder Traversal (Sorted Order):\n");

        tree.inorder(root);
    }
}