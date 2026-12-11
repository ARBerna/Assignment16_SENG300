public class UniqueCharacters
{
    public static boolean hasUniqueChars(String str)
    {
        if(str == null)
        {
            return true;
        }

        if(str.length() > 128)
        {
            return false;
        }

        boolean[] charSet = new boolean[128];

        for(int i = 0; i < str.length(); i++)
        {
            int val = str.charAt(i);

            if(charSet[val])
            {
                return false;
            }

            charSet[val] = true;
        }

        return true;
    }

    public static void main(String[] args)
    {
        String[] testInputs = {
            "abcdefg",
            "hello",
            "",
            "a",
            "Aa",
            "ab c d",
            "ab  c"
        };

        for(String text : testInputs)
        {
            System.out.println("\"" + text + "\" -> " + hasUniqueChars(text));
        }
    }
}