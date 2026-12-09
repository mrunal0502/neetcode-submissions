class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        HashSet<Character> row[] = new HashSet[9];
        HashSet<Character> col[] = new HashSet[9];
        HashSet<Character> box[] = new HashSet[9];

        for(int i=0; i<n; i++){
            row[i] = new HashSet<>();
            col[i] = new HashSet<>();
            box[i] = new HashSet<>();
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                char c = board[i][j];

                if(c=='.') continue;

                int boxIdx = (i/3)*3 + (j/3);

                if(row[i].contains(c)||col[j].contains(c)||box[boxIdx].contains(c)){
                    return false;
                }

                row[i].add(c);
                col[j].add(c);
                box[boxIdx].add(c);
            }
        }
        
        return true;
    }
}
