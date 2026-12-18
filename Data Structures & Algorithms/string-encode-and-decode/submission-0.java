class Solution {
    // this function returns string in such a way for eg 4#neet4#code
    public String encode(List<String> strs) {
        StringBuilder str = new StringBuilder();
        for (String s : strs) {
            str.append(s.length()).append("#").append(s);
        }
        return str.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0; // it will trace the encoded string length
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') {
                j++;
            }
            // first loop wherein j was #
            int length = Integer.parseInt(
                str.substring(i, j)); // including i, excluding j i.e 0 - the length 4
            i = j + 1; // i=2
            j = i + length; // j=6(start of second element)
            res.add(str.substring(i, j)); // res = ["neet"]
            i = j; // i=6
        }
        return res;
    }
}
