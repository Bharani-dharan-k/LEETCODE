class Solution {
    public boolean isAcronym(List<String> words, String s) {
        int n = words.size();
        StringBuilder result = new StringBuilder();
        for(int i = 0; i < n; i++){
            result.append(words.get(i).charAt(0));
        }
        String res = result.toString();
        return res.equals(s);
    }
}