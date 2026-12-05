class Solution {
    public String[] splitMessage(String message, int limit) {
        int n = message.length();

        for (int d = 1; d <= 5; d++) {
            int b = countParts(n, limit, d);
            if (b == -1) {
                return new String[0];
            }
            if (String.valueOf(b).length() > d)
                continue;

            String[] result = new String[b];
            int pos = 0;
            for (int a = 1; a <= b; a++) {
                int room = limit - 3 - String.valueOf(a).length() - d;
                int take =Math.min(room,n-pos);

                result[a-1]=message.substring(pos,pos+take)+ "<" + a + "/" + b + ">";
                pos+=take;
            }
            return result;
        }

        return new String[0];
    }

    private int countParts(int n,int limit, int d){
        int remaining = n; //part num
        int a=1; // current 
        while(remaining>0)
        {
            int room = limit-3-String.valueOf(a).length()-d;
            if(room<=0) return -1;
            remaining-=room;
            a++;
        }
        return a-1;
    }
}
