class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] count=new int[26];
        for(int i=0;i<chars.length();i++){
            count[chars.charAt(i)-'a']=limits[i];
        }
            int score=0;
            for(int i=0;i<word.length();i++){
                int index=word.charAt(i)-'a';

                if(count[index]>0){
                    score++;
                    count[index]--;
                }
                
            }
    
        return score;
    }
}