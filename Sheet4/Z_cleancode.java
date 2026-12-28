import java.io.*;
public class Z_cleancode {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));
        StringBuilder in = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) in.append(line).append('\n');

        StringBuilder out = new StringBuilder();
        int n = in.length();
        int i = 0;
        while (i < n) {
            char c = in.charAt(i);
            char d = i + 1 < n ? in.charAt(i + 1) : '\0';

            if (c == '/' && d == '/') {            // line comment: skip to newline
                while (i < n && in.charAt(i) != '\n') i++;
            } else if (c == '/' && d == '*') {     // block comment: skip past */
                int end = in.indexOf("*/", i + 2);
                i = end < 0 ? n : end + 2;
            } else if (c == '"' || c == '\'') {    // copy string/char literal as is
                out.append(c);
                i++;
                while (i < n && in.charAt(i) != c && in.charAt(i) != '\n') {
                    if (in.charAt(i) == '\\' && i + 1 < n) out.append(in.charAt(i++));
                    out.append(in.charAt(i++));
                }
                if (i < n && in.charAt(i) == c) out.append(in.charAt(i++));
            } else {
                out.append(c);
                i++;
            }
        }

        PrintStream ps = new PrintStream(System.out, true, "UTF-8");
        for (String s : out.toString().split("\n")) {
            if (!s.trim().isEmpty()) ps.println(s); // drop blank lines
        }
    }
}
