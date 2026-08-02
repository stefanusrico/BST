import java.util.Scanner;

/**
 * Implementasi Binary Search Tree (BST) dalam Java.
 * Fitur: insert, search, delete, dan traversal (inorder, preorder, postorder).
 *
 * Properti BST:
 * - Semua simpul di subtree kiri < nilai simpul induk
 * - Semua simpul di subtree kanan > nilai simpul induk
 */
public class BST {

    // Kelas untuk merepresentasikan satu simpul (node) pada tree
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    public BST() {
        root = null;
    }

    // ================= INSERT =================
    public void insert(int value) {
        root = insertRec(root, value);
    }

    private Node insertRec(Node current, int value) {
        // Jika ketemu tempat kosong, buat node baru di sini
        if (current == null) {
            return new Node(value);
        }

        if (value < current.data) {
            current.left = insertRec(current.left, value);
        } else if (value > current.data) {
            current.right = insertRec(current.right, value);
        }
        // Jika value == current.data, tidak dilakukan apa-apa (tidak ada duplikat)

        return current;
    }

    // ================= SEARCH =================
    public boolean search(int value) {
        return searchRec(root, value);
    }

    private boolean searchRec(Node current, int value) {
        if (current == null) {
            return false;
        }
        if (value == current.data) {
            return true;
        }
        return value < current.data
                ? searchRec(current.left, value)
                : searchRec(current.right, value);
    }

    // ================= DELETE =================
    public void delete(int value) {
        root = deleteRec(root, value);
    }

    private Node deleteRec(Node current, int value) {
        if (current == null) {
            return null; // value tidak ditemukan
        }

        if (value < current.data) {
            current.left = deleteRec(current.left, value);
        } else if (value > current.data) {
            current.right = deleteRec(current.right, value);
        } else {
            // Node yang dicari ditemukan

            // Kasus 1: tidak punya anak (leaf node)
            if (current.left == null && current.right == null) {
                return null;
            }

            // Kasus 2: hanya punya satu anak
            if (current.left == null) {
                return current.right;
            }
            if (current.right == null) {
                return current.left;
            }

            // Kasus 3: punya dua anak
            // Cari nilai terkecil di subtree kanan (successor)
            int successor = findMin(current.right);
            current.data = successor;
            current.right = deleteRec(current.right, successor);
        }

        return current;
    }

    private int findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node.data;
    }

    // ================= TRAVERSAL =================
    // Inorder: kiri -> akar -> kanan (menghasilkan urutan terurut/ascending)
    public void inorder() {
        StringBuilder sb = new StringBuilder();
        inorderRec(root, sb);
        System.out.println("Inorder   : " + sb.toString().trim());
    }

    private void inorderRec(Node node, StringBuilder sb) {
        if (node != null) {
            inorderRec(node.left, sb);
            sb.append(node.data).append(" ");
            inorderRec(node.right, sb);
        }
    }

    // Preorder: akar -> kiri -> kanan
    public void preorder() {
        StringBuilder sb = new StringBuilder();
        preorderRec(root, sb);
        System.out.println("Preorder  : " + sb.toString().trim());
    }

    private void preorderRec(Node node, StringBuilder sb) {
        if (node != null) {
            sb.append(node.data).append(" ");
            preorderRec(node.left, sb);
            preorderRec(node.right, sb);
        }
    }

    // Postorder: kiri -> kanan -> akar
    public void postorder() {
        StringBuilder sb = new StringBuilder();
        postorderRec(root, sb);
        System.out.println("Postorder : " + sb.toString().trim());
    }

    private void postorderRec(Node node, StringBuilder sb) {
        if (node != null) {
            postorderRec(node.left, sb);
            postorderRec(node.right, sb);
            sb.append(node.data).append(" ");
        }
    }

    // ================= VISUALISASI TREE (opsional, biar gampang dicek) =================
    public void printTree() {
        printTreeRec(root, "", true);
    }

    private void printTreeRec(Node node, String prefix, boolean isTail) {
        if (node == null) return;
        System.out.println(prefix + (isTail ? "+-- " : "|-- ") + node.data);
        if (node.left != null || node.right != null) {
            if (node.right != null) {
                printTreeRec(node.right, prefix + (isTail ? "    " : "|   "), node.left == null);
            }
            if (node.left != null) {
                printTreeRec(node.left, prefix + (isTail ? "    " : "|   "), true);
            }
        }
    }

    // ================= MAIN (DEMO) =================
    public static void main(String[] args) {
        BST tree = new BST();

        // 1. Membangun BST dengan menyisipkan beberapa nilai
        int[] values = {50, 30, 70, 20, 40, 60, 80, 10, 25};
        System.out.println("=== 1. Membangun BST ===");
        System.out.print("Menyisipkan nilai: ");
        for (int v : values) {
            System.out.print(v + " ");
            tree.insert(v);
        }
        System.out.println("\n");

        System.out.println("=== 2. Struktur Tree ===");
        tree.printTree();
        System.out.println();

        // 2. Traversal
        System.out.println("=== 3. Traversal ===");
        tree.inorder();
        tree.preorder();
        tree.postorder();
        System.out.println();

        // 3. Searching
        System.out.println("=== 4. Pencarian (Search) ===");
        int[] cariNilai = {40, 100};
        for (int cari : cariNilai) {
            boolean ketemu = tree.search(cari);
            System.out.println("Cari " + cari + " -> " + (ketemu ? "DITEMUKAN" : "TIDAK DITEMUKAN"));
        }
        System.out.println();

        // 4. Deletion - contoh 3 kasus penghapusan
        System.out.println("=== 5. Penghapusan (Delete) ===");

        System.out.println("-> Hapus 10 (leaf node / tidak punya anak)");
        tree.delete(10);
        tree.inorder();

        System.out.println("-> Hapus 30 (punya dua anak)");
        tree.delete(30);
        tree.inorder();

        System.out.println("-> Hapus 70 (punya satu anak setelah 60 masih ada)");
        tree.delete(70);
        tree.inorder();
        System.out.println();

        System.out.println("=== 6. Struktur Tree Setelah Penghapusan ===");
        tree.printTree();
    }
}