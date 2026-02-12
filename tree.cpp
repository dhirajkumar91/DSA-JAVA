// #include<iostream>
// using namespace std;

// struct Node {
//     int data;
//     Node* left;
//     Node* right;

//     Node(int value) {
//         data = value;
//         left = right = nullptr;
//     }
// };

// void inorder(Node* root) {
//     if(root == nullptr) {
//         return;
//     }
//     inorder(root->left);
//     cout<<root->data<<" ";
//     inorder(root->right);
// }

// void preorder(Node* root) {
//     if(root == nullptr) {
//         return;
//     }
//     cout<<root->data<<" ";
//     preorder(root->left);
//     preorder(root->right);
// }

// void postorder(Node* root) {
//     if(root == nullptr) {
//         return;
//     }
//     postorder(root->left);
//     postorder(root->right);
//     cout<<root->data<<" ";
// }

// Node* insert(Node* root, int key) {
//     if(root == nullptr) {
//         return new Node(key);
//     }

//     if(key < root->data) {
//         root->left = insert(root->left, key);
//     } else if(key > root->data) {
//         root->right = insert(root->right, key);
//     }

//     return root;
// }

// Node* findMin(Node* root) {
//     while(root->left != nullptr) {
//         root = root->left;
//     }

//     return root;
// }

// Node* deleteNode(Node* root, int key) {
//     if(root == nullptr) {
//         return root;
//     }

//     if(key < root->data) {
//         root->left = deleteNode(root->left, key);
//     } else if(key > root->data) {
//         root->right = deleteNode(root->right, key);
//     } else {
//         // Node found
//         //case1: No child
//         if(root->left == nullptr && root->right == nullptr) {
//             delete root;
//             return nullptr;
//         }
//         //case2: One child
//         else if(root->left == nullptr) {
//             Node* temp = root->right;
//             delete root;
//             return temp;
//         } else if(root->right == nullptr) {
//             Node* temp = root->left;
//             delete root;
//             return temp;
//         }
//         // case3: Two children
//         Node* successor = findMin(root->right);
//         root->data = successor->data;
//         root->right = deleteNode(root->right, successor->data);
//     }

//     return root;
// }


// int main() {
//     Node* root = nullptr;
//     root = insert(root, 50);
//     root = insert(root, 30);
//     root = insert(root, 20);
//     root = insert(root, 40);
//     root = insert(root, 70);
//     root = insert(root, 60);
//     root = insert(root, 80);

//     cout << "Inorder traversal: ";
//     inorder(root);
//     cout << "\n";

//     cout << "Preorder traversal: ";
//     preorder(root);
//     cout << "\n";

//     cout << "Postorder traversal: ";
//     postorder(root);
//     cout << "\n";

//     root = deleteNode(root, 20);
//     cout<< "After deleting 20, Inorder: ";
//     inorder(root);
//     cout << "\n";

//     root = deleteNode(root, 30);
//     cout<< "After deleting 30, Inorder: ";
//     inorder(root);
//     cout << "\n";

//     root = deleteNode(root, 999);
//     cout<< "After deleting 50, Inorder: ";
//     inorder(root);
//     cout << "\n";

//     return 0;
// }


#include<iostream>
using namespace std;

struct Node {
    int data;
    Node* left;
    Node* right;

    Node(int val) {
        data = val;
        left = right = nullptr;
    }
};

void inorder(Node* root) {
    if(root == nullptr) {
        return;
    }
    inorder(root->left);
    cout << root->data << " ";
    inorder(root->right);
}

void preorder(Node* root) {
    if(root == nullptr) {
        return;
    }

    cout << root->data << " ";
    preorder(root->left);
    preorder(root->right);
}

void postorder(Node* root) {
    if(root == nullptr) {
        return;
    }

    postorder(root->left);
    postorder(root->right);
    cout << root->data << " ";
}

Node* insert(Node* root, int key) {
    if(root == nullptr) {
        return new Node(key);
    }

    else if(root->data < key) {
        root->right = insert(root->right, key);
    }

    else {
        root->left = insert(root->left, key);
    }

    return root;
}

Node* inorderSuccessor(Node* root) {
    root = root -> right;
    while(root->left != nullptr) {
        root = root->left;
    }

    return root; 
}

Node* deleteNode(Node* root, int key) {
    if(root == nullptr) {
        return root;
    }

    if(key < root->data) {
        root->left = deleteNode(root->left, key);
    } else if(key > root->data) {
        root->right = deleteNode(root->right, key);
    } else {
        // key == root
        //case1: No child
        if(root->left == nullptr && root->right == nullptr) {
            delete root;
            return nullptr;
        } 
        //case2: One child
        else if(root->left == nullptr) {
            Node* temp = root->right;
            delete root;
            return temp;
        } else if(root->right == nullptr) {
            Node* temp = root->left;
            delete root;
            return temp;
        } else {
            //case3: Two children
            Node* successor = inorderSuccessor(root);
            root->data = successor->data;
            root->right = deleteNode(root->right, successor->data);
        }
    }

    return root; // If any invalid key is passed
}

int main() {
    Node *root = nullptr;
    root = insert(root, 50);
    root = insert(root, 30);
    root = insert(root, 20);
    root = insert(root, 35);
    root = insert(root, 80);
    root = insert(root, 90);
    root = insert(root, 60);

    inorder(root);
    cout << endl;
    
    deleteNode(root, 20);
    cout << endl;
    inorder(root);
    cout << endl;

    return 0;
}
