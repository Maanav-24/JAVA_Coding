class Node{
    int data;
    Node left, right;
    Node(int val){
        this.data = val;
    }
}
public class BST {
    static Node insert(int value, Node root){
        if(root == null){
            root = new Node(value);
        }
        else{
            if(value<root.data){
                root.left = insert(value, root.left);
            }
            else{
                root.right = insert(value, root.right);
            }
        }
        return root;
    }
    static void inorder(Node p){
        if(p==null)
        return;
        inorder(p.left);
        System.out.println(p.data);
        inorder(p.right);
    }
    static void preorder(Node p){
        if(p==null)
        return;
        System.out.println(p.data);
        preorder(p.left);
        preorder(p.right);
    }
    static void postorder(Node p){
        if(p==null)
        return;
        postorder(p.left);
        postorder(p.right);
        System.out.println(p.data);
    }
    public static void main(String [] args){
        Node root = null;
        root = insert(5,root);
        root = insert(10, root);
        root = insert(15, root);
        System.out.println("Inorder");
        inorder(root);
        System.out.println("Preorder");
        preorder(root);
         System.out.println("Postorder");
        postorder(root);
    }
}

