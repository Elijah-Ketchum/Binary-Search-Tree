package classes;

public class BST<E> {
	
/*===========================================================*/
// NESTED NODE CLASS
	public static class Node<E> {
		private Student element;
		private Node<Student> root;
		private Node<Student> parent;
		private Node<Student> rightChild;
		private Node<Student> leftChild;
		
		public Node(Student e, Node<Student> p, Node<Student> l, Node<Student> r) {
			element = e;
			parent = p;
			leftChild = l;
			rightChild = r;
		}
		
		public Student getElement() { return element; }
		public Node<Student> getRoot() { return root; }
		public Node<Student> getParent() { return parent; }
		public Node<Student> getLeftChild() { return leftChild; }
		public Node<Student> getRightChild() { return rightChild; }
		
		public void setParent(Node<Student> p) { parent = p; }
		public void setLeftChild(Node<Student> l) { leftChild = l; }
		public void setRightChild(Node<Student> r) { rightChild = r; }
	}
/*===========================================================*/
//	VARIABLES
	private static Node<Student> root;
	private static Node<Student> currentNode;
	private static int height;
	private static Node<Student> emptyNode;
	
/*===========================================================*/
//	INSERT
	public static void insert(String key, String object) {
		Student newStudent = new Student(key, object);
		
		Node<Student> myStudent = new Node<>(newStudent, emptyNode, emptyNode, emptyNode);
		
		int collisions = 0;
		int childrenSet = 0;
		
	//	if root doesn't exist
		if (root == emptyNode) {
			root = myStudent;			
		} else {
			currentNode = root;
			
		//	while current node exists
			while (childrenSet < 73) {
				childrenSet++;				
				collisions++;
				
			//	if currentNode's key > given key
				
				if (Integer.parseInt(currentNode.getElement().getId()) > Integer.parseInt(key)) {
										
				//	if left child doesn't exist
					if (currentNode.getLeftChild() == emptyNode) {
						currentNode.setLeftChild(myStudent);
						currentNode.getLeftChild().setParent(currentNode);
						break;
					} else {
						setCurrentNode(currentNode.getLeftChild());
					}
				} else if (Integer.parseInt(currentNode.getElement().getId()) < Integer.parseInt(key)) {
										
				//	if right child doesn't exist
					if (currentNode.getRightChild() == emptyNode) {
						currentNode.setRightChild(myStudent);
						currentNode.getRightChild().setParent(currentNode);						
						break;
					} else {
						setCurrentNode(currentNode.getRightChild());
					}
				}
				else {
					System.out.println("ERROR - Key already exists for another object");
					break;
				}
			}
		}
		
		if (collisions > height) {
			height = collisions;
		}
	}
	
/*===========================================================*/
//	REINSERT
	public static void reinsert(Node<Student> removedNode) {		
		int collisions = 0;
		int childrenSet = 0;
		
	//	if root doesn't exist
		if (root == emptyNode) {
			root = removedNode;			
		} else {
			currentNode = root;
			
		//	while current node exists
			while (childrenSet < 73) {
				childrenSet++;				
				collisions++;
				
			//	if currentNode's key > given key
				if (Integer.parseInt(currentNode.getElement().getId()) > Integer.parseInt(removedNode.getElement().getId())) {
										
				//	if left child doesn't exist
					if (currentNode.getLeftChild() == emptyNode) {
						currentNode.setLeftChild(removedNode);
						removedNode.setParent(currentNode);  // don't remember why this is here
						break;
					} else {
						setCurrentNode(currentNode.getLeftChild());
					}
				} else if (Integer.parseInt(currentNode.getElement().getId()) < Integer.parseInt(removedNode.getElement().getId())) {
										
				//	if right child doesn't exist
					if (currentNode.getRightChild() == emptyNode) {
						currentNode.setRightChild(removedNode);
						removedNode.setParent(currentNode);						
						break;
					} else {
						setCurrentNode(currentNode.getRightChild());
					}
				}
				else {
					System.out.println("ERROR - Key already exists for another object");
					break;
				}
			}
		}
		
		if (collisions > height) {
			height = collisions;
		}
	}
	
/*===========================================================*/
//	SEARCH
	public static Node<Student> search(String key) {
		int childrenChecked = 0;

		//	if root doesn't exist
			if (root == emptyNode) {
				System.out.println("ERROR - Binary tree is empty");
				return emptyNode;
			} else {
				currentNode = root;
				
			//	while current node exists
				while (childrenChecked < 73) {
					childrenChecked++;
						
				//	if currentNode key == given key, return currentNode
				//	else if currentNode key > given key, currentNode = leftChild
				//	else if currentNode key < given key, currentNode = rightChild
				//	else return emptyNode
					if (Integer.parseInt(currentNode.getElement().getId()) == Integer.parseInt(key)) {
						return (currentNode);
					} else if (Integer.parseInt(currentNode.getElement().getId()) > Integer.parseInt(key) && currentNode.getLeftChild() != emptyNode) {
						setCurrentNode(currentNode.getLeftChild());
					} else if (Integer.parseInt(currentNode.getElement().getId()) < Integer.parseInt(key) && currentNode.getRightChild() != emptyNode) {
						setCurrentNode(currentNode.getRightChild());
					} else {
						return emptyNode;
					}
				}
			}
		System.out.println("ERROR - function 'node<Student> search(key)' is programmed wrong. Returning 'emptyNode'");
		return emptyNode;
	}
	
/*===========================================================*/
//	REMOVE
	public static String remove(String key) {
		setCurrentNode(search(key));
		
		int childrenChecked = 0;
		
		//	if root doesn't exist
			if (root == emptyNode) {
			//	create new root
				return "ERROR - Binary tree is empty";
			}
			else {
				currentNode = root;
				
			//	while current node exists
				while (childrenChecked < 73) {
					childrenChecked++;
					
				//	if currentNode's key == given key
					if (Integer.parseInt(currentNode.getElement().getId()) == Integer.parseInt(key)) {
						Node<Student> removeNode = currentNode;
						
					//	if currentNode is a left child
						if (currentNode == currentNode.getParent().getLeftChild()) {
							currentNode.getParent().setLeftChild(currentNode.getRightChild());
						} else {
							currentNode.getParent().setRightChild(currentNode.getRightChild());
						}
						
					//	sets the right child's parent to the currentNode's parent
						currentNode.getRightChild().setParent(currentNode.getParent());
						
					//	Reinserts remaining nodes
						if (currentNode.getLeftChild() != null) {
							
							reinsert(removeNode);
						}
						
					//	END OF FUNCTION
						return ("Removed " + removeNode.getElement().getId());
						
					} else if (Integer.parseInt(currentNode.getElement().getId()) > Integer.parseInt(key) && currentNode.getLeftChild() != emptyNode) {
							setCurrentNode(currentNode.getLeftChild());
					} else if (Integer.parseInt(currentNode.getElement().getId()) < Integer.parseInt(key)  && currentNode.getRightChild() != emptyNode) {
						setCurrentNode(currentNode.getRightChild());
					} else {
						return ("Search result: " + key + "not found");
					}
				}
			}
		return ("ERROR - search(key) is programmed wrong");
	}
	
/*===========================================================*/
//	GET HEIGHT
	public static int height() {
		return height;
	}

/*===========================================================*/
//	SET NODE
	public static void setCurrentNode(Node<Student> newNode) {
		currentNode = newNode;
	}
	
/*===========================================================*/
}
