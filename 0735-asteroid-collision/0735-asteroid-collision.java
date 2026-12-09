class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        
        Stack<Integer> stack = new Stack<>();

        for (int asteroid : asteroids) {
            if (asteroid > 0) {
                stack.push(asteroid);
                continue;
            }

            while (!stack.isEmpty() && stack.peek() > 0 && stack.peek() < Math.abs(asteroid)) {
                stack.pop();
            }

            if (stack.isEmpty() || stack.peek() < 0) {
                stack.push(asteroid);
            }
            else if (Math.abs(asteroid) == stack.peek()) {
                stack.pop();
            }
        }

        int[] answer = new int[stack.size()];

        for (int index = answer.length - 1; index >= 0; index--) {
            answer[index] = stack.pop();
        }

        return answer;
    }
}