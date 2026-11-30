/*
Problem: Roti–Parantha (Minimum Time Required)
You are given P paranthas that need to be cooked and N cooks in a kitchen. Each cook has a rank represented by an integer.

The time taken by a cook to prepare paranthas depends on their rank.

A cook with rank R takes R minutes to cook the first parantha.

The same cook takes 2 * R minutes to cook the second parantha.

The same cook takes 3 * R minutes to cook the third parantha.

Similarly, the time increases by R for each additional parantha.

Your task is to find the minimum time required to cook all P paranthas.

Input:-
An integer P representing the total number of paranthas.

An integer N representing the total number of cooks.

An array cook[] containing the ranks of all N cooks.

Example
Input:
P = 10
N = 4
cook[] = {1, 2, 3, 4}

Output:
12

Explanation:

There are 10 paranthas and 4 cooks with ranks {1, 2, 3, 4}.

In 12 minutes:

Cook with rank 1 can make 4 paranthas (1 + 2 + 3 + 4 = 10 minutes).

Cook with rank 2 can make 2 paranthas (2 + 4 = 6 minutes).

Cook with rank 3 can make 2 paranthas (3 + 6 = 9 minutes).

Cook with rank 4 can make 1 parantha (4 minutes).

Total = 4 + 2 + 2 + 1 = 9 paranthas.

Therefore, the correct minimum time is actually 15 minutes, not 12.



*/

public class Roti_Parantha_Problem {

    static boolean isValidAns(int totalParantha, int[] cook, int totalCooks, int timeLimit) {
        int paranthaCount = 0;
        for (int i = 0; i < cook.length; i++) {
            int currentCookRank = cook[i];
            int timeTaken = 0;
            int j = 1;

            while (timeTaken <= timeLimit) {
                if (timeTaken + j * currentCookRank <= timeLimit) {
                    timeTaken = timeTaken + j * currentCookRank;
                    paranthaCount++;
                    j++;
                } else {
                    break;
                }

            }
            if (paranthaCount >= totalParantha) {
                return true;
            }
        }
        if (paranthaCount >= totalParantha) {
            return true;
        } else {
            return false;
        }
    }

    static int minTimeToCookParanthas(int p, int[] cook, int n) {
        // p=no of paranthas to cook
        // n=no of cooks
        int maxRank = -1;
        for (int i = 0; i < cook.length; i++) {
            if (cook[i] > maxRank) {
                maxRank = cook[i];
            }
        }
        int s = 0;
        int e = maxRank * (p * (p + 1) / 2);
        int ans = -1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (isValidAns(p, cook, n, mid)) {
                ans = mid;
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int p = 10;
        int n = 4;
        int[] cook = { 1, 2, 3, 4 };
        int ans = minTimeToCookParanthas(p, cook, n);
        System.out.println(ans);
    }
}
