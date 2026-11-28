class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        // Step 1: Count frequency of every factor
        int freq[] = new int[n + 1];

        for (int i = 0; i < n; i++) {
            freq[items[i][0]]++;
        }

        // Step 2: Count how many items are divisible by each factor
        int divisible[] = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += i) {
                divisible[i] += freq[j];
            }
        }

        // Step 3: Store price and bonus purchase capacity
        long arr[][] = new long[n][2];

        long minPrice = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int factor = items[i][0];
            int price = items[i][1];

            // Exclude the item itself
            long free = divisible[factor] - 1;

            arr[i][0] = price;
            arr[i][1] = free;

            minPrice = Math.min(minPrice, price);
        }

        // Step 4: Sort items by price
        Arrays.sort(arr, (a, b) -> Long.compare(a[0], b[0]));

        // Step 5: Greedily purchase bonus copies
        long remaining = budget;
        long bonusCount = 0;

        for (int i = 0; i < n; i++) {

            long price = arr[i][0];
            long capacity = arr[i][1];

            // Expensive bonus purchases are not beneficial
            if (price > 2 * minPrice) {
                break;
            }

            // Maximum bonus purchases affordable
            long canBuy = remaining / price;

            long take = Math.min(capacity, canBuy);

            bonusCount += take;
            remaining -= take * price;

            // Cannot afford another bonus purchase
            if (take < capacity) {
                break;
            }
        }

        // Step 6: Spend remaining budget on cheapest normal items
        long normalCount = remaining / minPrice;

        return (int) (2 * bonusCount + normalCount);

    }
}