class Solution {
    public boolean exist(char[][] board, String word) {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {

                if (search(board, word, i, j, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    static boolean search(char[][] board, String word,
                          int row, int col, int index) {

        if (index == word.length()) {
            return true;
        }

        if (row < 0 || row >= board.length ||
            col < 0 || col >= board[0].length ||
            board[row][col] != word.charAt(index)) {

            return false;
        }

        char temp = board[row][col];
        board[row][col] = '#';

        boolean found =
            search(board, word, row - 1, col, index + 1) ||
            search(board, word, row + 1, col, index + 1) ||
            search(board, word, row, col - 1, index + 1) ||
            search(board, word, row, col + 1, index + 1);

        board[row][col] = temp;

        return found;
    }
}



class Solution {
    public int maxProduct(int[] nums) {
        int left=1;
        int right=1;
        int n=nums.length;
        int ans=nums[0];

        for(int i=0;i<n;i++){
            right*=nums[n-1-i];
            left*=nums[i];

            ans=Math.max(ans,Math.max(left,right));

            if(left==0){
                left=1;
            }
            if(right==0){
                right=1;
            }
        }

        
        return ans;
        
    }
}
