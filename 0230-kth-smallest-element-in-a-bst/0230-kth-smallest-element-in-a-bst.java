class Solution {
     ArrayList<Integer> list = new ArrayList<>();
    public int kthSmallest(TreeNode root, int k) {
 
display(root);
 
return list.get(k-1);
}

public void display(TreeNode root)
{
    if (root==null)
    {
        return;
    }
    display(root.left);
    list.add(root.val);
    display(root.right);
}

}
        /*
        Stack<TreeNode> stack = new Stack<>();
        TreeNode ptr = root;

        while(ptr != null || !stack.isEmpty())
        {
            while(ptr != null)
            {
                stack.push(ptr);
                ptr = ptr.left;
            }

            ptr = stack.pop();
            k--;

            if(k == 0)
            {
                return ptr.val;
            }

            ptr = ptr.right;
        }

        return -1;
    }
}*/