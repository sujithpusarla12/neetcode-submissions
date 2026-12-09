class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0; i<9; i++){
            Set<Character> set1 = new HashSet<>();
            Set<Character> set2 = new HashSet<>();
            for(int j=0; j<9; j++){
                if(board[i][j] != '.') if(!set1.add(board[i][j])) return false;
                if(board[j][i] != '.') if(!set2.add(board[j][i])) return false;
            }
        }
        for(int i=0; i<9; i+=3){
            for(int j=0; j<9; j+=3){
                Set<Character> set = new HashSet<>();
                for(int k =i; k<i+3; k++){
                    for(int l=j; l<j+3; l++){
                        if(board[k][l] != '.') if(!set.add(board[k][l])) return false;
                        
                    }
                }
            }
        }
        return true;
    }
}