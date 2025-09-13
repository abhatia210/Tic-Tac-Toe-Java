
public class Choices
{
    private static int w = 800/3;
    private static int h = 600/3;
    public static boolean humanChoice(String[][] board, String human, String ai)
    {
        if(Mouse.buttonJustPressed)
        {
            int col = (int)(Math.floor(Mouse.x/w));
            int row = (int)(Math.floor(Mouse.y/h));
            if(col >=0 && col < 3 && row >= 0 && row < 3)
            {
                if(board[row][col].equals(""))
                {
                    board[row][col] = human;
                    return true;
                }
            }
        }
        return false;
    }
    
    public static void  aiChoice(String[][] board, String human, String ai)
    {
        /*boolean moveComplete = false;
        while(!moveComplete)
        {
            int randomX = (int)(Math.random()*3);
            int randomY = (int)(Math.random()*3);
            if(board[randomX][randomY].equals(""))
            {
                moveComplete = true;
                board[randomX][randomY] = ai;
            }
        }*/
        int bestScore = Integer.MIN_VALUE;
        int[] moveLoc = {0,0};
        for (int i = 0; i<board.length; i++) {
            for (int j = 0; j<board[0].length; j++) {
                if (board[i][j].equals("")) {
                    board[i][j] = ai;
                    int score = minimax(board, 0, false, human, ai);
                    board[i][j] = "";
                    if (score > bestScore) {
                        bestScore = score;
                        moveLoc[0] = i;
                        moveLoc[1] = j;
                    }
                }
            }
        }
        
        board[moveLoc[0]][moveLoc[1]] = ai;
        
    }
  
    public static int minimax(String[][] b, 
                              int depth, 
                              boolean computerTurn, 
                              String human, 
                              String ai)
    {
        if(!checkWinner(b).equals("")) {
            if(checkWinner(b).equals(ai)) {
                return 10 - depth;
            }
            else if (checkWinner(b).equals(human)) {
                return -10 + depth;
            }
            else {
                return 0;
            }
        }
        
        if (computerTurn) {
            int bestScore = Integer.MIN_VALUE;
            for (int i = 0; i<b.length; i++) {
                for (int j = 0; j<b[0].length; j++) {
                    if (b[i][j].equals("")) {
                        b[i][j] = ai;
                        int score = minimax(b, depth + 1, false, human, ai);
                        b[i][j] = "";
                        if (score > bestScore) {
                            bestScore = score;
                        }
                    }
                }
            }
            return bestScore;
        }
        else {
            int bestScore = Integer.MAX_VALUE;
            for (int i = 0; i<b.length; i++) {
                for (int j = 0; j<b[0].length; j++) {
                    if (b[i][j].equals("")) {
                        b[i][j] = human;
                        int score = minimax(b, depth + 1, true, human, ai);
                        b[i][j] = "";
                        if (score < bestScore) {
                            bestScore = score;
                        }
                    }
                }
            }
            return bestScore;
        }
    }
    
    public static String checkWinner(String[][] b)
    {
        String winner = "";
        for(int i = 0; i < 3; i++)
        {
            if(b[i][0].equals(b[i][1]) && 
               b[i][1].equals(b[i][2]) &&
               b[i][0] != "")
            {
                winner =b[i][0];
            }
            if(b[0][i].equals(b[1][i]) && 
               b[1][i].equals(b[2][i]) &&
               b[0][i] != "")
            {
                winner =b[0][i];
            }
        }
        if(b[0][0].equals(b[1][1]) && 
               b[1][1].equals(b[2][2]) &&
               b[1][1] != "")
        {
            winner =b[1][1];
        }
        if(b[2][0].equals(b[1][1]) && 
               b[1][1].equals(b[0][2]) &&
               b[1][1] != "")
        {
            winner =b[1][1];
        }
        if(winner.equals("") && openSpots(b) ==0)
        {
            winner = "tie";
        }
        
    
        return winner;
    }
    
    public static int openSpots(String[][] b)
    {
        int count = 0;
        for(int i = 0; i < 3; i++)
        {
            for(int j = 0; j < 3; j++)
            {
                if(b[i][j].equals(""))
                {
                    count++;
                }
            }
        }
        return count;
    }
}


