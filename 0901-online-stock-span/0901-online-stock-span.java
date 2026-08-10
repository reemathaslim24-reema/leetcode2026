import java.util.Stack;

class StockSpanner {

    Stack<Integer> stack;
    int day = 0;

    public StockSpanner() {
        stack = new Stack<>();
    }

    public int next(int price) {

        while (!stack.isEmpty() && prices[stack.peek()] <= price) {
            stack.pop();
        }

        int span;

        if (stack.isEmpty()) {
            span = day + 1;
        } else {
            span = day - stack.peek();
        }

        stack.push(day);
        prices[day] = price;
        day++;

        return span;
    }

    int[] prices = new int[100000];
}