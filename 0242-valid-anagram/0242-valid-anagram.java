class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        int[] countnumb = new int[26];

        for(int i = 0; i < s.length(); i++){
            countnumb[s.charAt(i) - 'a']++;
            countnumb[t.charAt(i) - 'a']--;
        }

        for(int j = 0; j < countnumb.length; j++){
            if(countnumb[j] != 0){
                return false;
            }
        }

        return true;
    }
}