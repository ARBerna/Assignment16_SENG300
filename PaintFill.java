import java.util.Arrays;

public class PaintFill 
{

    public static boolean paintFill(char[][] screen, int r, int c, char newColor) 
    {
        if (screen == null || screen.length == 0 || screen[0].length == 0) 
        {
            return false;
        }

        if (r < 0 || r >= screen.length || c < 0 || c >= screen[0].length) 
        {
            return false;
        }

        if (screen[r][c] == newColor) 
        {
            return false;
        }

        paintFillHelper(screen, r, c, screen[r][c], newColor);
        return true;
    }

    private static void paintFillHelper(char[][] screen, int r, int c, char originalColor, char newColor) 
    {
        if (r < 0 || r >= screen.length || c < 0 || c >= screen[0].length) 
        {
            return;
        }

        if (screen[r][c] == originalColor) 
        {
            screen[r][c] = newColor;
            paintFillHelper(screen, r - 1, c, originalColor, newColor);
            paintFillHelper(screen, r + 1, c, originalColor, newColor);
            paintFillHelper(screen, r, c - 1, originalColor, newColor);
            paintFillHelper(screen, r, c + 1, originalColor, newColor);
        }
    }

    public static void printScreen(char[][] screen) 
    {
        for (char[] row : screen) 
        {
            System.out.println(Arrays.toString(row));
        }

        System.out.println();
    }

    public static void main(String[] args) 
    {
        char[][] screen = {
            {'B', 'B', 'B', 'G', 'G'},
            {'B', 'R', 'R', 'G', 'G'},
            {'B', 'R', 'R', 'R', 'G'},
            {'B', 'B', 'G', 'G', 'G'}
        };

        System.out.println("Original Screen:");
        printScreen(screen);

        System.out.println("Test 1 - Fill 'R' at (1, 1) with 'Y':");
        paintFill(screen, 1, 1, 'Y');
        printScreen(screen);

        System.out.println("Test 2 - Fill 'Y' at (1, 1) with 'Y' again (Changed? " + paintFill(screen, 1, 1, 'Y') + ")");

        System.out.println("Test 3 - Out of bounds at (-1, 0) (Changed? " + paintFill(screen, -1, 0, 'W') + ")");
    }
}