public class Solution {
    public static int maxProfit(int[] prices) {
        // el precio más barato visto hasta hoy
        int minPrice = Integer.MAX_VALUE;
        // la mejor ganancia encontrada
        int best = 0;
        for (int price : prices) {
            // ¿hoy es el día más barato?
            minPrice = Math.min(minPrice, price);
            // ¿cuánto gano si vendo hoy?
            best = Math.max(best, price - minPrice);
        }
        return best;
    }

    public static void main(String[] args) {
        int[] prices = {8, 3, 6, 2, 9, 5};
        System.out.println(maxProfit(prices));
        // precios que solo bajan
        int[] falling = {9, 7, 4, 1};
        System.out.println(maxProfit(falling));
    }
}
