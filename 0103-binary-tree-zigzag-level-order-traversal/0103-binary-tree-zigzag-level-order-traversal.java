
class Solution {
    
    private TreeNode zzHelp(TreeNode root,int childLevel,List<List<Integer>> ll){
        if(root==null || (root.left==null && root.right==null)) return root;
        if(ll.size()<=childLevel) {
            if(childLevel%2==0)
                ll.add(new ArrayList());
            else
                ll.add(new LinkedList());
        }
        TreeNode left = zzHelp(root.left,childLevel+1,ll);
        TreeNode right = zzHelp(root.right,childLevel+1,ll);

        if(childLevel%2==0){
            //l to r for child
            if(left!=null) ll.get(childLevel).add(left.val);
            if(right!=null) ll.get(childLevel).add(right.val);
        }else{
            if(left!=null) ll.get(childLevel).addFirst(left.val);
            if(right!=null) ll.get(childLevel).addFirst(right.val);
        }
        return root;
    }

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ll = new ArrayList();
        if(root==null) return ll;
        ll.add(new ArrayList());
        ll.get(0).add(root.val);
        zzHelp(root,1,ll);
        return ll;
    }
    
}