import java.util.Arrays;

public class MagicIndex
{
    public static int findMagicIndex(int[] arr)
    {
        if(arr == null || arr.length == 0)
        {
            return -1;
        }

        return binarySearch(arr, 0, arr.length - 1);
    }

    private static int binarySearch(int[] arr, int start, int end)
    {
        if(end < start)
        {
            return -1;
        }

        int mid = start + (end - start) / 2;

        if(arr[mid] == mid)
        {
            return mid;
        }

        else if(arr[mid] > mid)
        {
            return binarySearch(arr, start, mid - 1);
        }

        else
        {
            return binarySearch(arr, mid + 1, end);
        }
    }

    public static void main(String[] args)
    {
        int[][] testArrays = {
            {-40, -20, -1, 1, 2, 3, 5, 7, 9, 12, 13},
            {0, 2, 3, 4, 5},
            {-5, -3, 0, 1, 4},
            {1, 2, 3, 4, 5},
            {}
        };

        for(int[] arr : testArrays)
        {
            System.out.println(Arrays.toString(arr) + " -> Magic Index: " + findMagicIndex(arr));
        }
    }
}