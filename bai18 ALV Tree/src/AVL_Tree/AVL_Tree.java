package AVL_Tree;

public class AVL_Tree<T extends Comparable<T>> {
    private TreeNode<T> root;
    public AVL_Tree() {this.root=null;}
    public TreeNode<T> getRoot() { return root; }
    public void setRoot(TreeNode<T> root) { this.root = root; }

    //  NEW: lấy chiều cao node
    private int getHeight(TreeNode<T> node) {
        // nếu null-> height=0
        return node ==null ? 0: node.getHeight();  // toán tử 3 ngôi: điều kiện? đúng: sai
    }
    //  NEW: tính balance factor
    private int getBalance(TreeNode<T> node) {
        // balance = left height - right height
        return node == null ? 0 : getHeight(node.getLeft()) - getHeight(node.getRight());
    }
    //  NEW: xoay phải
    private TreeNode<T> rightRotate(TreeNode<T> y) {

        TreeNode<T> x = y.getLeft();     // node con trái
        TreeNode<T> T2 = x.getRight();   // subtree trung gian

        // thực hiện xoay
        x.setRight(y);
        y.setLeft(T2);

        //  cập nhật lại height sau khi xoay
        y.setHeight(Math.max(getHeight(y.getLeft()), getHeight(y.getRight())) + 1);
        x.setHeight(Math.max(getHeight(x.getLeft()), getHeight(x.getRight())) + 1);

        // trả về root mới
        return x;
    }
    //  NEW: xoay trái
    private TreeNode<T> leftRotate(TreeNode<T> x) {

        TreeNode<T> y = x.getRight();    // node con phải
        TreeNode<T> T2 = y.getLeft();

        // thực hiện xoay
        y.setLeft(x);
        x.setRight(T2);

        //  cập nhật height
        x.setHeight(Math.max(getHeight(x.getLeft()), getHeight(x.getRight())) + 1);
        y.setHeight(Math.max(getHeight(y.getLeft()), getHeight(y.getRight())) + 1);

        return y;
    }
    public TreeNode<T> insertRecursive(TreeNode<T> root, T data) {

        // ===== BST insert như cũ =====
        if (root == null) {
            TreeNode<T> newNode = new TreeNode<>(data);
            setRoot(newNode);
            return newNode;
        }

        if (data.compareTo(root.getData()) < 0) {
            root.setLeft(insertRecursive(root.getLeft(), data));
        }
        else if (data.compareTo(root.getData()) > 0) {
            root.setRight(insertRecursive(root.getRight(), data));
        }
        else {
            System.out.println("Duplicate value");
            return root;
        }
        //  NEW: Update height after inserting.
        root.setHeight(1 + Math.max(getHeight(root.getLeft()), getHeight(root.getRight())));
        // NEW: calculate the balance factor
        int balance = getBalance(root);
        // ===== 4 CASE AVL =====
        //  LL (left-left imbalance)
        if (balance > 1 && data.compareTo(root.getLeft().getData()) < 0) {
            return rightRotate(root);
        }
        //  RR (right-right imbalance)
        if (balance < -1 && data.compareTo(root.getRight().getData()) > 0) {
            return leftRotate(root);
        }
        //  LR (left-right imbalance)
        if (balance > 1 && data.compareTo(root.getLeft().getData()) > 0) {
            root.setLeft(leftRotate(root.getLeft()));
            return rightRotate(root);
        }
        //  RL (right-left imbalance)
        if (balance < -1 && data.compareTo(root.getRight().getData()) < 0) {
            root.setRight(rightRotate(root.getRight()));
            return leftRotate(root);
        }

        return root;
    }
    //=============Delete===========
    public TreeNode<T> findLeftMostNode(TreeNode<T> root){
        if(root == null){return null;}
        TreeNode<T> leftMost=root;
        while (leftMost.getLeft()!=null){
            leftMost=leftMost.getLeft();
        }
        return leftMost;
    }
    public TreeNode<T> delete(TreeNode<T> root, T key){
        if (root == null){
            return null;
        }
        // Step 1: Identify the node to be deleted.
        if(key.compareTo(root.getData())<0){
            root.setLeft(delete(root.getLeft(),key));
        }
        else if(key.compareTo(root.getData())>0){
            root.setRight(delete(root.getRight(),key));
        }
        //B2 delete node
        else{
            //Case 1: The node to be deleted is a leaf node.
            if(root.getLeft() == null && root.getRight() == null){return null;}
            //Case 2.1: has only one animal on the left
            if (root.getLeft()!=null && root.getRight()==null){return root.getLeft();}
            //Case 2.2: only has one animal on the right
            if(root.getRight()!=null && root.getLeft()==null) {return root.getRight();}
            //Case 3: has both children
            TreeNode<T> leftMost=findLeftMostNode(root.getRight());
            root.setData(leftMost.getData());
            root.setRight(delete(root.getRight(),leftMost.getData()));
        }
        //  NEW: nếu node bị xóa → null
        if (root == null) return null;

        //  cập nhật height
        root.setHeight(1 + Math.max(getHeight(root.getLeft()), getHeight(root.getRight())));

        //  tính balance
        int balance = getBalance(root);

        //  LL
        if (balance > 1 && getBalance(root.getLeft()) >= 0)
            return rightRotate(root);

        //  LR
        if (balance > 1 && getBalance(root.getLeft()) < 0) {
            root.setLeft(leftRotate(root.getLeft()));
            return rightRotate(root);
        }

        //  RR
        if (balance < -1 && getBalance(root.getRight()) <= 0)
            return leftRotate(root);

        //  RL
        if (balance < -1 && getBalance(root.getRight()) > 0) {
            root.setRight(rightRotate(root.getRight()));
            return leftRotate(root);
        }
        return root;
    }
    //===========search============
    public TreeNode<T> Search(TreeNode<T> root, T key){
        if(root == null){return null;}
        if(key.compareTo(root.getData())<0){
            return Search(root.getLeft(),key);
        }
        else if(key.compareTo(root.getData())>0){
            return Search(root.getRight(),key);
        }
        else {
            return root;
        }
    }
    //=============Traverse=============
    public void PreOrder(TreeNode<T> currentNode){
        //Node -> L-> R
        if(currentNode == null){return;}
        System.out.println(currentNode.getData()+" ");
        PreOrder(currentNode.getLeft());
        PreOrder(currentNode.getRight());
    }
    public void InOrder(TreeNode<T> currentNode){
        // L -> Node -> R
        if(currentNode == null){return;}
        InOrder(currentNode.getLeft());
        System.out.println(currentNode.getData()+" ");
        InOrder(currentNode.getRight());
    }
    public void PostOrder(TreeNode<T> currentNode){
        // L -> R -> Node
        if(currentNode == null){return;}
        PostOrder(currentNode.getLeft());
        PostOrder(currentNode.getRight());
        System.out.println(currentNode.getData()+" ");
    }
}
