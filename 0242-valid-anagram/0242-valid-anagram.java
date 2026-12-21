class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i =0;i<s.length();i++){
            char c = s.charAt(i);
            if(hm.containsKey(c)){
                hm.put(c,hm.get(c)+1);
            }
            else{
                hm.put(c,1);
            }
        }
        for(int i =0;i<t.length();i++){
            char a = t.charAt(i);
            if(!hm.containsKey(a)){
                return false;
            }
            if(hm.containsKey(a)){
                if(hm.get(a) <= 0){
                    return false;
                }
                else{
                    hm.put(a,hm.get(a) -1);
                }
            }
        }return true;
    }
}