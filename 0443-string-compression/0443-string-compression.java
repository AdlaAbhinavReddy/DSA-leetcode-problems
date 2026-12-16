class Solution {
    public int compress(char[] chars) {
        int index=0,count=0;
        for(int i =0;i<chars.length;i++){
            count=0;
            char ch=chars[i];
            while(i<chars.length && chars[i]==ch){
                count++;
                i++;
            }
            chars[index++] = ch;
            if(count>1){
               String str = String.valueOf(count);
                for (char dig : str.toCharArray()) {
                    chars[index++] = dig;
                }
            }
            i--;
        }
        return index;
    }
}