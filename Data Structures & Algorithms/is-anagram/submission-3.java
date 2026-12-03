class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())return false;
        char[] schar = s.toCharArray();
        char[] tchar = t.toCharArray();
        Arrays.sort(schar);
        Arrays.sort(tchar);
        int left = 0;
        int right = 0;

        while(left < schar.length){
            if(schar[left] != tchar[right]){
                return false;
            }else{
                left++;
                right++;
            }
        }

        return true;
    }
}
