public class transpose{
    public static void main(String[] arg){
        int [][] matrix = {
            {10,20},
            {30,40}
        };
        int rows = matrix.length;
        int cols = matrix[0].length;
        int [][] transpose = new int [cols][rows];
        for(int i = 0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                transpose[i][j] = matrix[j][i];
            }
        }
        for(int i = 0;i<rows;i++){
            for(int j = 0;j < cols;j++){
                System.out.print(transpose [i][j] + " ");
            }
            System.out.println();
        } 
    }
}