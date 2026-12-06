public class Search_In_Almost_Sorted_Array {
    static int findIndex(int[] arr, int target) {
        int s = 0;
        int e = arr.length - 1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (mid - 1 >= 0 && arr[mid - 1] == target) {
                return mid - 1;
            }
            if (arr[mid] == target) {
                return mid;
            }
            if (mid + 1 < arr.length && arr[mid + 1] == target) {
                return mid + 1;
            }

            if (target > arr[mid]) {
                s = mid + 1; // you acn add mid+2 for more optimization
            } else {
                e = mid - 1; // you acn add mid-2 for more optimization
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = { 10, 20, 40, 50, 60, 80, 70 };
        System.out.println(findIndex(arr, 70));
    }
}
