class Solution {

    public String encode(List<String> strs) {
        StringBuilder res = new StringBuilder();
        for(String s : strs){
            res.append(s.length()).append('#').append(s);
        }
        return res.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i=0;
        while(i<str.length()){
            int j = i;
            //when we encounter '#' we break out of while and
            while(str.charAt(j) != '#'){
                j++;
            } 
            //does not include 'j' so we get the charracter as 
            //4#code-> we get 4 but it is a char so we do Integer.parseInt
            //  i   j       
            int length = Integer.parseInt(str.substring(i, j));
            i=j+1;
            j = i + length;
            res.add(str.substring(i,j));
            i=j; //onto next 
        }
        return res;
    }
}
