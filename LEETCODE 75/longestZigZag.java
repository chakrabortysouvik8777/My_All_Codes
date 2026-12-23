class Solution {
int ans = 0;
public int longestZigZag(TreeNode root) {
dfs(root, true, 0);
dfs(root, false, 0);
return ans;
}
private void dfs(TreeNode node, boolean wentLeft, int length) {
if (node == null) return;
ans = Math.max(ans, length);
if (wentLeft) {
dfs(node.right, false, length + 1);
dfs(node.left, true, 1);
} else {
dfs(node.left, true, length + 1);
dfs(node.right, false, 1);
}
}
}
