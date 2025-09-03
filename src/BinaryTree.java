class Node{
    int data;
    Node left;
    Node right;
    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
public class BinaryTree {
    static Node createNode(int val){
        return new Node(val);
    }
    static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }
    static void postorder(Node root){
        if(root==null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }
    static void Inorder(Node root){
        if(root==null){
            return;
        }
        Inorder(root.left);
        Inorder(root.right);
        System.out.print(root.data + " ");
    }

    public static void main(String[] args) {
        BinaryTree bt=new BinaryTree();
        Node root=createNode(1);

        root.left=createNode(2);
        root.right=createNode(3);
        root.left.left=createNode(4);
        root.right.right=createNode(7);
        root.left.right=createNode(5);
        root.right.left=createNode(6);
        root.left.right.left=createNode(8);
        root.right.left.left=createNode(15);
        root.right.left.right=createNode(9);
        System.out.println("inorder");
        Inorder(root);
        System.out.println("");
        System.out.print("preorder");
        System.out.println("");
        preorder(root);
        System.out.println("");
        System.out.println("postorder");
        postorder(root);
    }
}
