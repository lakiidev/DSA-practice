class Solution {
    public String reorderSpaces(String text) {
        int spaces = 0;
        for (char c : text.toCharArray()) if (c == ' ') spaces++;

        String[] words = text.trim().split("\\s+");
        int gaps = words.length-1;

        StringBuilder sb = new StringBuilder();

        if(gaps==0)
        {
            sb.append(words[0]);
            for (int i = 0; i < spaces; i++) sb.append(' ');
            return sb.toString();
        }

        int each=spaces/gaps;
        int extra=spaces%gaps;
        
        for(int i=0;i<words.length;i++)
        {
            sb.append(words[i]);
            if(i<words.length-1)
            {
                for(int s=0;s<each;s++) sb.append(' ');
            }

        }

        for(int i=0;i<extra;i++) sb.append(' ');

        return sb.toString();
    }
}
