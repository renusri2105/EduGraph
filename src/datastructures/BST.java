package datastructures;

import models.Course;

class BSTNode {

    Course course;
    BSTNode left;
    BSTNode right;

    public BSTNode(Course course) {
        this.course = course;
        left = null;
        right = null;
    }
}

public class BST {

    BSTNode root;

    // Insert Node
    public BSTNode insert(BSTNode root, Course course) {

        if (root == null) {
            return new BSTNode(course);
        }

        if (course.getCourseId() < root.course.getCourseId()) {
            root.left = insert(root.left, course);
        } else {
            root.right = insert(root.right, course);
        }

        return root;
    }

    // Inorder Traversal
    public void inorder(BSTNode root) {

        if (root != null) {

            inorder(root.left);

            System.out.println(root.course);

            inorder(root.right);
        }
    }
}