package AVL_Tree;

public class TreeNode<T> {
    private T data;
    private TreeNode<T> left;
    private TreeNode<T> right;
    //New: chiều cao của Node (Phục vụ ALV)
    private int height;
    //Constructor
    public TreeNode(T data) {
        this.data = data;
        // New: Node mới luôn có leaf -> height =1
        this.height = 1;
    }
    public TreeNode(){}
    public void setData(T data) { this.data = data; }
    public void setLeft(TreeNode<T> left) { this.left = left; }
    public void setRight(TreeNode<T> right) { this.right = right; }
    //  NEW: setter cho height
    public void setHeight(int height) { this.height = height; }

    public T getData() { return data; }
    public TreeNode<T> getLeft() { return left; }
    public TreeNode<T> getRight() { return right; }

    //  NEW: getter cho height
    public int getHeight() { return height; }
}
