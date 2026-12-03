class Solution {
    public List<String> decoded;
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<strs.size(); i++){
            sb.append(strs.get(i));
            if(i<strs.size()-1){
                sb.append(" ");
            }
        }

        decoded = strs;

        return sb.toString();
    }

    public List<String> decode(String str) {
        return decoded;
    }
}
