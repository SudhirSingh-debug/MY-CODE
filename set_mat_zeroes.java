public class set_mat_zeroes {
    public static void main(String[] args) {
        int[][] matrix = {{1,1,1},{1,0,1},{1,1,1}};

        for(int i=0; i<matrix.length; i++)
        {
            for(int j=0; j<matrix[0].length; j++)
            {
                if(matrix[i][j] == 0)
                {
                    for(int m=0; m<matrix[0].length; m++)
                    {
                        matrix[i][m] = 0;
                    }
                    for(int l=0; l<matrix.length; l++)
                    {
                        matrix[l][j] = 0;
                    }
                    break;
                }
            }
    
        }


        for (int i=0; i<matrix.length; i++) {
            for (int j = 0; j<matrix[0].length; j++) {
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }
    }
    
}
