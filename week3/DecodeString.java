public class DecodeString {
    private int i = 0;

    public String decodeString(String s) {
        StringBuilder res = new StringBuilder();

        while (i < s.length() && s.charAt(i) != ']') {
            if (!Character.isDigit(s.charAt(i))) {
                res.append(s.charAt(i++));
            } else {
                int k = 0;
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    k = k * 10 + s.charAt(i++) - '0';
                }
                i++; // skip '['
                String decoded = decodeString(s);
                i++; // skip ']'
                while (k-- > 0) {
                    res.append(decoded);
                }
            }
        }

        return res.toString();
    }

    public static void main(String[] args) {
        System.out.println(new DecodeString().decodeString("3[a]2[bc]"));      // aaabcbc
        System.out.println(new DecodeString().decodeString("3[a2[c]]"));       // accaccacc
        System.out.println(new DecodeString().decodeString("2[abc]3[cd]ef"));  // abcabccdcdcdef
    }
}