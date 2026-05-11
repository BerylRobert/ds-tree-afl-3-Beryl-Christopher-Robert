package tree;

public class my_Tree {
    int node;
    my_Tree childLeft;
    my_Tree childRight;
 
    public my_Tree(int node) {
        this.node = node;
        this.childLeft = null;
        this.childRight = null;
    }
}