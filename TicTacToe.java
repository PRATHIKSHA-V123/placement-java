import java.util.Random;
import java.util.Scanner;
class TicTacToe{
    public static void main(String[] arg){
        char[][]board = {
            {'1','2','3'},
            {'4','5','6'},
            {'7','8','9'}
        };
        TicTacToe game = new TicTacToe();
        int moves = 0;
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        while(true){
            game.printboard(board);
            System.out.print("Enter the pos from 1 to 9: ");
            int pos = sc.nextInt();
            int row =  (pos - 1)/3;
            int col = (pos - 1)%3;
        }
    }
    void printboard(char[][]board){
        for(int i = 0;i<3;i++){
            for(int j =0;j<3;j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
    
}