public class Main {

    public static long minDaysToCollectWater(long W, int[] warr, int[] refill) {
        int n = warr.length;
        long low = 0, high = (long) 1e18, ans = -1;

        while (low <= high) {
            long mid = low + (high - low) / 2;

            if (canCollectInDays(mid, W, warr, refill)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    private static boolean canCollectInDays(long days, long W, int[] warr, int[] refill) {
        long total = 0;
        for (int i = 0; i < warr.length; i++) {
            long uses = days / refill[i] + 1;
            total += (long) warr[i] * uses;
            if (total >= W) return true;
        }
        return total >= W;
    }

    public static void main(String[] args) {
        long W = 20;
        int[] warr = {3, 5};
        int[] refill = {1, 2};
        System.out.println("Minimum days: " + minDaysToCollectWater(W, warr, refill));
    }
}