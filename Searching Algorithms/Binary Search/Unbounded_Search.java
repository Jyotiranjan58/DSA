//lecture 50 love babbar
//Unbounded Search using Binary Search

public class Unbounded_Search {
    public int unboundedSearch(InfiniteArray arr, int target) {
        if (arr.get(0) == target) {
            return 0;
        }
        int i = 1;
        while (arr.get(i) <= target) {
            i = i * 2;
        }
        if (arr.get(i) > target) {
            int s = i / 2;
            int e = i;
            while (s <= e) {
                int mid = s + (e - s) / 2;
                if (arr.get(mid) > target) {
                    e = mid - 1;
                } else {
                    s = mid + 1;
                }
            }
        } else {
            return -1;
        }
        return -1;
    }
}
