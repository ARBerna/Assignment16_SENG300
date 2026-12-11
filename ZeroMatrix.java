import java.util.Arrays;

public class ZeroMatrix
{
    public static void setZeros(int[][] matrix)
    {
        if(matrix == null) || matrix.length == 0 || matrix[0].length == 0)
        {
            return;
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean firstRowHasZero = false;
        boolean firstColHasZero = false;

        for(int j = 0; j < cols; j++)
        {
            if(matrix[0][j] == 0)
            {
                firstRowHasZero = true;
                break;
            }
        }

        for(int i = 0; i < rows; i++)
        {
            if(matrix[i][0] == 0)
            {
                firstColHasZero = true;
                break;
            }
        }

        for(int i = 1; i < rows; i++)
        {
            for(int j = 1; j < cols; j++)
            {
                if(matrix[i][j] == 0)
                {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

                // 4. Zero out rows based on markers in the first column
        for (int i = 1; i < rows; i++) 
        {
            if (matrix[i][0] == 0) 
            {
                for (int j = 1; j < cols; j++) 
                {
                    matrix[i][j] = 0;
                }
            }
        }

        // 5. Zero out columns based on markers in the first row
        for (int j = 1; j < cols; j++) 
        {
            if (matrix[0][j] == 0) 
            {
                for (int i = 1; i < rows; i++) 
                {
                    matrix[i][j] = 0;
                }
            }
        }

        // 6. Zero out first row if needed
        if (firstRowHasZero) 
        {
            for (int j = 0; j < cols; j++) 
            {
                matrix[0][j] = 0;
            }
        }

        // 7. Zero out first column if needed
        if (firstColHasZero) 
        {
            for (int i = 0; i < rows; i++) 
            {
                matrix[i][0] = 0;
            }
        }
    }

    public static void printMatrix(int[][] matrix)
    {
        for(int[] row : matrix)
        {
            System.out.println(Arrays.toString(row));
        }

        System.out.println();
    }

    public static void main(String[] args) 
    {
        // Test 1: Standard 3x4 rectangular matrix with a single zero
        int[][] test1 = {
            {1, 2, 3, 4},
            {5, 0, 7, 8},
            {9, 10, 11, 12}
        };
        System.out.println("Test 1 (Single zero in middle):");
        setZeroes(test1);
        printMatrix(test1);

        // Test 2: Zero in the first row/column (edge case for marker storage)
        int[][] test2 = {
            {0, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("Test 2 (Zero at [0][0]):");
        setZeroes(test2);
        printMatrix(test2);

        // Test 3: Matrix with no zeros
        int[][] test3 = {
            {1, 2},
            {3, 4}
        };
        System.out.println("Test 3 (No zeros):");
        setZeroes(test3);
        printMatrix(test3);
    }
}