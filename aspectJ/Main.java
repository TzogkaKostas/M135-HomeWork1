public class Main {
	public static void main(String[] args) throws Exception{
		Tree tree = new Tree();
		
		for (int i = 0; i < 20; i++) {
			InsertThread insertThread = new InsertThread(tree, i);
			insertThread.start();
		}

		for (int i = 0; i < 20; i++) {
			if (i%6 == 0) {
				DeleteThread deleteThread = new DeleteThread(tree, i);
				deleteThread.start();
			}
		}

		for (int i = 0; i < 20; i++) {
			if (i%4 == 0) {
				LookupThread lookupThread = new LookupThread(tree, i);
				lookupThread.start();
			}
		}
	}
}

class InsertThread extends Thread {
	private Tree tree;
	private int key;

	public InsertThread(Tree tree, int key) {
		this.tree = tree;
		this.key = key;
	}
 
	public void run() {
		tree.insert(key);
	}
}

class DeleteThread extends Thread {
	private Tree tree;
	private int key;

	public DeleteThread(Tree tree, int key) {
		this.tree = tree;
		this.key = key;
	}
 
	public void run() {
		tree.delete(key);
	}
}

class LookupThread extends Thread {
	private Tree tree;
	private int key;
	private boolean status;

	public LookupThread(Tree tree, int key) {
		this.tree = tree;
		this.key = key;
	}
 
	public void run() {
		this.status = tree.lookup(key);
	}

	public boolean getStatus() {
		return this.status;
	}
}