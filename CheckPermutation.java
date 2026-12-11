public class CheckPermutation
{
    public static boolean isPermutation(String s1, String s2)
    {
        if(s1 == null || s2 == null)
        {
            return false;
        }

        if(s1.length() != s2.length())
        {
            return false;
        }

        int[] charCounts = new int[128];

        for(int i = 0; i < s1.length(); i++)
        {
            charCounts[s1.charAt(i)]++;
        }

        for(int i = 0; i < s2.length(); i++)
        {
            int val = s2.charAt(i);
            charCounts[val]--;

            if(charCounts[val] < 0)
            {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args)
    {
        String[][] testPairs = {
            {"listen", "silent"},
            {"hello", "world"},
            {"abc", "abcd"},
            {"", ""},
            {"God", "dog"}, 
            {"dog ", "god"},
            {"aabb", "abab"}
        };

        for(String[] pair : testPairs)
        {
            System.out.println("\"" + pair[0] + "\" & \"" + pair[1] + "\" -> " + isPermutation(pair[0], pair[1]));
        }
    }
}