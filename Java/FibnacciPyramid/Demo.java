public class Demo{
    public static void main(String[] args) {
        String s = "happy";
        StringBuilder ans = new StringBuilder();

        boolean plus = true; // alternate

        for (char c : s.toCharArray()) {
            if (plus) {
                ans.append((char)(c + 1));
            } else {
                ans.append((char)(c - 1));
            }
            plus = !plus; // flip
        }

        System.out.println(ans.toString());
    }
}
