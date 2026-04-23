public class stock_buy_and_sell {
    public static void main(String[] args) {
        
        int[] arr = {10, 7, 5, 8, 11, 9};

        int min_price = Integer.MAX_VALUE;
        int max_profit = 0;

        for(int price: arr)
        {
            if(min_price>price)
            {
                min_price=price;
            }
            else
            {
                max_profit=Math.max(max_profit, price-min_price);
            }
        }

        System.out.println(max_profit);
    }
}
