import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class TicTacToeV5 extends Drawing {

    public static void main(String[] args) {
        Runner.project = new TicTacToeV5();
        Runner.project.drawGrid = drawGrid;
        Runner.project.directions = directions;
        Runner.project.windowTitle = windowTitle;
        Runner.main();
    }
    //Change this to false to turn off the grid
    static boolean drawGrid = false;
    //Change the strings in the the array to display your directions for your project
    static String[] directions = {"r to restart",
                                  "space to start"
                                  };
    static String windowTitle = "Tic Tac Toe";
    //Global Variables go here
    String[][] board = {{"","",""},
                        {"","",""},
                        {"","",""}};
    int w = 800/3;
    int h = 600/3;
    
    String ai = "X";
    String human = "O";
    String currentPlayer = "";
    String startingPlayer = ai;
    
    String phase = "startup";
                     
    @Override
    public void drawPerFrame(Graphics2D g2d)  
    { 
        if(phase.equals("startup"))
        {
            board = new String[][] {{"","",""},
                        {"","",""},
                        {"","",""}};
            
            currentPlayer = startingPlayer;            
            phase = "game";
            
        }
        else if(phase.equals("game"))
        {
            
            
            if(currentPlayer.equals(human))
            {
                boolean changeTurn = Choices.humanChoice(board, human, ai);
                if(changeTurn)
                    currentPlayer = ai;
            }
            else
            {
                Choices.aiChoice(board, human, ai);
                currentPlayer = human;
            }
            
            
            String winner = checkWinner(board);
            if(! winner.equals(""))
            {
                if(winner.equals("tie"))
                    phase = "tie";
                else if(winner.equals("X"))
                    phase = "ai won";
                else
                    phase = "human won";
                
            }
        }
        else if(phase.equals("human won"))
        {
            drawHumanWon(g2d);
        }
        else if(phase.equals("ai won"))
        {
            drawAIWon(g2d);
        }
        else //tie
        {
            drawTie(g2d);
        }
        if(Keys.r)
        {
            phase = "startup";
        }
        drawBoard(g2d);
        
    
        
    }
    
    
    public String checkWinner(String[][] b)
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
    
    
    public int openSpots(String[][] b)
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
    
    public void drawBoard(Graphics2D g2d)
    {
        g2d.setColor(Color.white);
        g2d.setStroke(new BasicStroke(8));
        g2d.drawLine(w,0,w,3*h);
        g2d.drawLine(2*w,0,2*w,3*h);
        g2d.drawLine(0,h, 3*w, h);
        g2d.drawLine(0,2*h, 3*w, 2*h);
        
        for(int i = 0; i < 3; i++)
        {
            for(int j = 0; j < 3; j++)
            {
                int left =   w * j;
                int top =    h * i;
                
                if( board[i][j].equals(human))
                {
                    g2d.setColor(Color.blue);
                    g2d.drawOval(left+10, top+10, w-20,h-20);
                }
                else if(board[i][j].equals(ai))
                {
                    g2d.setColor(Color.magenta);
                    g2d.drawLine(left+10, top+10, left + w-20, top + h-20);
                    g2d.drawLine(left + w-20, top+10, left+10, top + h-20);
                }
            }
        }
        if(currentPlayer.equals(ai))
        {
            g2d.setColor(Color.yellow);
            g2d.setFont(new Font("helvetica", Font.PLAIN, 20));
            g2d.drawString("Computer's Turn, please wait.",300,300);
        }
        else
        {
            g2d.setColor(Color.green);
            g2d.setFont(new Font("helvetica", Font.PLAIN, 20));
            g2d.drawString("Your Turn, choose wisely.",300,30);
        }
    }
    public void drawHumanWon(Graphics2D g2d)
    {
        g2d.setColor(Color.white);
        g2d.setFont(new Font("helvetica", Font.PLAIN, 30));
        g2d.drawString("HUMAN WON",200,200);
    }
    public void drawAIWon(Graphics2D g2d)
    {
        g2d.setColor(Color.white);
        g2d.setFont(new Font("helvetica", Font.PLAIN, 30));
        g2d.drawString("AI WON",200,200);
    }
    public void drawTie(Graphics2D g2d)
    {
        g2d.setColor(Color.white);
        g2d.setFont(new Font("helvetica", Font.PLAIN, 30));
        g2d.drawString("Tie",200,200);
    }
    public void printBoard(String[][] b)
    {
        for(String[] row:b)
        {
            for(String s:row)
                System.out.print(s+" ");
            System.out.println();
        }
            
    }
}






