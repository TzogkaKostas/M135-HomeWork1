public class Tree {
	private TreeNode root;

	Tree() {
		root = null;
	}

	void insert(int key){
		root = _insert(root, key);
		System.out.println(key + " was inserted");
	}

	private TreeNode _insert(TreeNode root, int key) {
		if (root == null) {
			return new TreeNode(key);
		}

		if (key < root.getKey()) {
			TreeNode treeNode = _insert(root.getLeft(), key);
			root.setLeft(treeNode);
		}
		else if (key > root.getKey()) {
			TreeNode treeNode = _insert(root.getRight(), key);
			root.setRight(treeNode);
		}

		return root;
	}

	void delete(int key) {
		root = _delete(root, key);
		System.out.println(key + " was deleted (tried)");
	}

	private TreeNode _delete(TreeNode root, int key) {
		if (root == null)
			return root;
	
		if (key < root.getKey()) {
			TreeNode treeNode = _delete(root.getLeft(), key);
			root.setLeft(treeNode);
		}
		else if (key > root.getKey()) {
			TreeNode treeNode = _delete(root.getRight(), key);
			root.setRight(treeNode);
		}
		else {
			if (root.getLeft() == null)
				return root.getRight();
		  	else if (root.getRight() == null)
				return root.getLeft();
	
			int foundKey = findMinValue(root.getRight());
			root.setKey(foundKey);

			TreeNode treeNode = _delete(root.getRight(), root.getKey());
			root.setRight(treeNode);
		}
	
		return root;
	}

	private int findMinValue(TreeNode root)  { 
		int minValue = root.getKey(); 
		
        while (root.getLeft() != null)  { 
            minValue = root.getLeft().getKey(); 
            root = root.getLeft(); 
        } 
        return minValue; 
	}
	
	boolean lookup(int key) {
		boolean status = _lookup(root, key) != null ? true : false;
		System.out.println(key + " lookup: " + status);
		return status;
	}

	private TreeNode _lookup(TreeNode root, int key)  { 
		if (root == null || root.getKey() == key) 
			return root;

		if (key < root.getKey()) 
			return _lookup(root.getLeft(), key); 
		else
			return _lookup(root.getRight(), key); 
	} 

	void inorder() {
		_inorder(root);
		System.out.println();
	}
	
	private void _inorder(TreeNode root) {
		if (root != null) {
			_inorder(root.getLeft());
		  	System.out.print(root.getKey() + ", ");
		  	_inorder(root.getRight());
		}
	}
}

class TreeNode {
	TreeNode(int key) {
		this.key = key;
		this.left = null;
		this.right = null;
	}

	int getKey() {return this.key;}
	void setKey(int key) {this.key = key;}
	TreeNode getLeft() {return this.left;}
	TreeNode getRight() {return this.right;}
	void setLeft(TreeNode treeNode) {this.left = treeNode;}
	void setRight(TreeNode treeNode) {this.right = treeNode;}
	
	private int key;
	private TreeNode left, right;
}
