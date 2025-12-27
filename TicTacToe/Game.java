import java.util.*;
class Game
{
    public static void main(String args[])
    {
       Tictaktoa2 t = new Tictaktoa2();
        Humanplayer p1 = new Humanplayer("S", 'X');
        Humanplayer p2 = new Humanplayer("R", 'O');
    //   cp= currentplayer
    Humanplayer cp=p1;
    
    while(true)
    {
    System.out.println(cp.name+"turn");
    cp.makemove();
    Tictaktoa2.printboard();
    if(Tictaktoa2.checkwin()||Tictaktoa2.rowcheckwin()||Tictaktoa2.crosscheck())
    {
        System.out.print(cp.name+" won");
        break;
    }
    else
    {
        if(cp==p1)
        {
            cp=p2;
        }
        else
        {
            cp=p1;
        }
    }
    }
       
    }
}
 class Tictaktoa2
{
    static char[][] board;

    public Tictaktoa2()
    {
       board=new char[3][3];
       initboard();
    }
    void initboard()
    {
        for(int i=0;i<board.length;i++)
        {
            for(int j=0;j<board[i].length;j++)
            {
                board[i][j]=' ';
            }
        }
    }
    static void printboard()
    {
        System.out.println("---------------");
   
         for(int i=0;i<board.length;i++)
        {
            System.out.print(" | ");
            for(int j=0;j<board[i].length;j++)
            {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("---------------");
        }
    }
    static void placemark(int row,int colm,char mark)
    {
        if(row>=0 && row<=2 && colm>=0 && colm<=2)
        {
            board[row][colm]=mark;
        }
        else
        {
            System.out.println("invalid position");
        }
        
    }
    static boolean checkwin()
    {
        for(int i=0;i<=2;i++)
        {
        for(int j=0;j<=2;j++)
        {
    
            if(board[i][j]!=' '&&board[0][j]==board[1][j]&&board[1][j]==board[2][j])
            {
                return true;
            }
            
            
        }
        }
        return false;
    }
    
    static boolean rowcheckwin()
    {
        for(int i=0;i<=2;i++)
        {
            for(int j=0;j<3;j++)
            {
                if(board[i][j]!=' '&&board[i][0]==board[i][1]&&board[i][1]==board[i][2])
                {
                    return true;
                }
            }
        }
        return false;
    }
    
    static boolean crosscheck() {
    // Check primary diagonal
    if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
        return true;
    }

    // Check secondary diagonal
    if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
        return true;
    }

    return false;
}

}

public class Humanplayer
{
    String name;
    char mark;
     public Humanplayer(String name,char mark)
    {
        this.name=name;
        this.mark=mark;
    }
    void makemove()
    {

        Scanner sc=new Scanner(System.in);
        int row;
        int colm;
        do
        {
        System.out.println("enter your row and column");
         row=sc.nextInt();
         colm=sc.nextInt();
        }
        while(!check(row,colm));
        {
            Tictaktoa2.placemark(row,colm,mark);
        }
        
    }
    boolean check(int row,int colm)
    {
        if(row<=2 && row>=0 && colm>=0 && colm<=2)
        {
            if(Tictaktoa2.board[row][colm]==' ')
            {
                return true;
            }
        }
        return false;
    }
    
}