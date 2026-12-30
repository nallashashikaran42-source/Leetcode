
import java.util.*;

class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashSet<String> seen = new HashSet<>();
        HashSet<String> duplicate = new HashSet<>();
        for (String s : arr) {
            if (seen.contains(s)) {
                duplicate.add(s);
            } else {
                seen.add(s);
            }
        }
        for (String s : arr) {

            if (!duplicate.contains(s)) {
                k--;

                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}
